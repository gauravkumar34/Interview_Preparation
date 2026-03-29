package LLD.PaymentProcessSystem.services;

import LLD.PaymentProcessSystem.enums.PaymentMethod;
import LLD.PaymentProcessSystem.models.Payment;
import LLD.PaymentProcessSystem.models.PaymentRequest;
import LLD.PaymentProcessSystem.models.Wallet;
import LLD.PaymentProcessSystem.repository.PaymentRepository;
import LLD.PaymentProcessSystem.repository.WalletRepository;

import java.util.Optional;
import java.util.concurrent.*;

public class PaymentService {

    // -------------------------------------------------------
    // Dependencies — all injected (Dependency Inversion)
    // -------------------------------------------------------
    private final PaymentRepository repository;
    private final PaymentGateway      gateway;
    private final NotificationService notifier;
    private final WalletRepository walletRepo;

    // Thread pool for async notifications — separate from main payment threads
    private final ExecutorService notificationExecutor =
            Executors.newFixedThreadPool(10);

    // Thread pool for processing payments concurrently
    // Use bounded queue — reject if overwhelmed (backpressure)
    private final ExecutorService paymentExecutor =
            new ThreadPoolExecutor(
                    20,                          // core threads
                    50,                          // max threads
                    60L, TimeUnit.SECONDS,       // idle thread timeout
                    new LinkedBlockingQueue<>(1000), // bounded queue = backpressure
                    new ThreadPoolExecutor.CallerRunsPolicy() // if full, caller thread processes
            );

    public PaymentService(PaymentRepository repository,
                          PaymentGateway gateway,
                          NotificationService notifier,
                          WalletRepository walletRepo) {
        this.repository  = repository;
        this.gateway     = gateway;
        this.notifier    = notifier;
        this.walletRepo  = walletRepo;
    }

    // -------------------------------------------------------
    // MAIN ENTRY POINT — called by controller / API layer
    // -------------------------------------------------------
    public Payment initiatePayment(PaymentRequest request) {

        // ── STEP 1: IDEMPOTENCY CHECK ──────────────────────
        // If same idempotencyKey seen before, return the existing payment
        // This prevents double-charge on retried HTTP requests
        Optional<Payment> existing =
                repository.findByIdempotencyKey(request.getIdempotencyKey());

        if (existing.isPresent()) {
            System.out.println("Duplicate request detected. Returning cached result.");
            return existing.get(); // same result, no side effects
        }

        // ── STEP 2: CREATE PAYMENT IN PENDING STATE ────────
        Payment payment = new Payment(request);
        repository.save(payment); // persist immediately so we own this idempotencyKey

        // ── STEP 3: SUBMIT TO THREAD POOL ─────────────────
        // Returns a Future — but for LLD interview, we can process synchronously
        // In production, this would be async with a callback
        CompletableFuture
                .runAsync(() -> processPayment(payment, request), paymentExecutor)
                .exceptionally(ex -> {
                    payment.markFailed();
                    repository.save(payment);
                    return null;
                });

        return payment; // Return PENDING immediately to caller (async flow)
    }

    // -------------------------------------------------------
    // CORE PROCESSING LOGIC — runs inside paymentExecutor thread
    // -------------------------------------------------------
    private void processPayment(Payment payment, PaymentRequest request) {

        // ── STEP 4: WALLET DEBIT (thread-safe) ────────────
        if (request.getMethod() == PaymentMethod.WALLET) {
            Wallet wallet = walletRepo.findByUserId(request.getPayerId())
                    .orElseThrow(() -> new RuntimeException("Wallet not found"));

            long amountPaise = request.getAmount()
                    .getAmount()
                    .multiply(java.math.BigDecimal.valueOf(100))
                    .longValue();

            boolean debited = wallet.debit(amountPaise); // CAS loop inside
            if (!debited) {
                payment.markFailed();
                repository.save(payment);
                notifyAsync(request.getPayerId(), "Payment failed: insufficient balance");
                return;
            }
        }

        // ── STEP 5: MARK PROCESSING ────────────────────────
        payment.markProcessing();
        repository.save(payment);

        // ── STEP 6: GATEWAY CALL WITH RETRY ───────────────
        GatewayResponse response = callGatewayWithRetry(payment, 3);

        // ── STEP 7: UPDATE FINAL STATUS ───────────────────
        if (response.success()) {
            payment.markSuccess();
        } else {
            payment.markFailed();
            // Compensate wallet if we already debited
            if (request.getMethod() == PaymentMethod.WALLET) {
                rollbackWallet(request);
            }
        }

        repository.save(payment);

        // ── STEP 8: NOTIFY USER (async — don't block) ─────
        String msg = response.success()
                ? "Payment of " + request.getAmount() + " successful!"
                : "Payment failed: " + response.errorMessage();

        notifyAsync(request.getPayerId(), msg);
    }

    // -------------------------------------------------------
    // RETRY WITH EXPONENTIAL BACKOFF
    // -------------------------------------------------------
    private GatewayResponse callGatewayWithRetry(Payment payment, int maxAttempts) {
        int attempt = 0;
        long waitMs = 100; // start with 100ms

        while (attempt < maxAttempts) {
            try {
                GatewayResponse response = gateway.process(payment);
                if (response.success()) return response; // happy path

                // Transient failure — retry
                System.out.printf("Gateway attempt %d failed. Retrying in %dms%n",
                        attempt + 1, waitMs);
                attempt++;
                Thread.sleep(waitMs);
                waitMs *= 2; // exponential: 100 → 200 → 400ms

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // restore interrupt flag
                break;
            } catch (Exception e) {
                System.out.println("Gateway exception: " + e.getMessage());
                attempt++;
            }
        }

        // All retries exhausted
        return new GatewayResponse(false, null, "Max retries exceeded");
    }

    // -------------------------------------------------------
    // ASYNC NOTIFICATION — fires and forgets
    // -------------------------------------------------------
    private void notifyAsync(String userId, String message) {
        CompletableFuture
                .runAsync(() -> notifier.notify(userId, message), notificationExecutor)
                .exceptionally(ex -> {
                    // Log but don't fail the payment for notification errors
                    System.err.println("Notification failed: " + ex.getMessage());
                    return null;
                });
    }

    // -------------------------------------------------------
    // WALLET ROLLBACK — compensating transaction
    // -------------------------------------------------------
    private void rollbackWallet(PaymentRequest request) {
        walletRepo.findByUserId(request.getPayerId())
                .ifPresent(wallet -> {
                    long amountPaise = request.getAmount()
                            .getAmount()
                            .multiply(java.math.BigDecimal.valueOf(100))
                            .longValue();
                    wallet.credit(amountPaise); // atomic add — always safe
                    walletRepo.save(wallet);
                });
    }

    // Graceful shutdown — drain queues before dying
    public void shutdown() throws InterruptedException {
        paymentExecutor.shutdown();
        notificationExecutor.shutdown();
        paymentExecutor.awaitTermination(30, TimeUnit.SECONDS);
        notificationExecutor.awaitTermination(10, TimeUnit.SECONDS);
    }
}

//    Interview Q&A — the hard questions
//        Q: Why CompletableFuture.runAsync and not a plain thread?
//
//        Raw threads don't reuse. Every new Thread() creates OS overhead. ExecutorService maintains a warm pool — tasks are queued and picked up by idle threads. At 10k TPS, creating 10k threads would crash the JVM.
//
//        Q: Why ThreadPoolExecutor with a bounded queue instead of Executors.newFixedThreadPool?
//
//        newFixedThreadPool uses an unbounded LinkedBlockingQueue. Under surge traffic, it queues millions of tasks — OutOfMemoryError. Our bounded queue of 1000 + CallerRunsPolicy applies backpressure: if the system is overwhelmed, the HTTP thread itself processes the task, naturally slowing the ingest rate.
//
//        Q: Why volatile on Payment.status?
//
//        Without volatile, a thread updating status writes to its CPU cache. Other threads reading it see a stale value from their own cache. volatile forces writes to main memory and reads from main memory — all threads see the latest value.
//
//        Q: Why synchronized on markSuccess() and markProcessing() inside Payment?
//
//        These are state transition guards. Two threads must not simultaneously call markProcessing() and markSuccess(). synchronized on the Payment instance ensures only one thread executes the transition at a time.
//
//        Q: Why save payment to DB before the gateway call?
//
//        Idempotency. If the gateway call succeeds but our DB write fails afterward, we have no record of it. By saving first with status PENDING, we can always look up a payment and reconcile later. This is the "write-ahead" pattern.
//
//        Q: What if the wallet debit succeeds but the gateway fails and rollback also fails?
//
//        This is the distributed transaction problem. In an interview, the correct answer is: use an outbox pattern or a saga — record the intended rollback as a pending event in the DB. A background reconciliation job retries it. Never rely on in-process rollback for financial operations.
//
