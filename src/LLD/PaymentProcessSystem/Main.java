package LLD.PaymentProcessSystem;

import LLD.PaymentProcessSystem.config.PaymentEvent;
import LLD.PaymentProcessSystem.config.PaymentEventBus;
import LLD.PaymentProcessSystem.enums.EventType;
import LLD.PaymentProcessSystem.enums.PaymentMethod;
import LLD.PaymentProcessSystem.models.*;
import LLD.PaymentProcessSystem.repository.PaymentRepository;
import LLD.PaymentProcessSystem.repository.WalletRepository;
import LLD.PaymentProcessSystem.services.*;

import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        // ── Wire up all dependencies ───────────────────────
        PaymentRepository repo     = new InMemoryPaymentRepository();
        PaymentGateway gateway  = new MockPaymentGateway();
        NotificationService notifier = new ConsoleNotificationService();
        WalletRepository walletRepo = new InMemoryWalletRepository();

        PaymentService service = new PaymentService(repo, gateway, notifier, walletRepo);
        PaymentEventBus eventBus = new PaymentEventBus(4); // 4 consumer threads

        // ── Create 2 users with wallets ────────────────────
        User alice = new User("Alice", "alice@example.com");
        User bob   = new User("Bob",   "bob@example.com");

        Wallet aliceWallet = new Wallet(alice.getUserId(), 200_000L); // ₹2000
        walletRepo.save(aliceWallet);

        // ── Simulate 5 concurrent payment requests ─────────
        ExecutorService testThreads = Executors.newFixedThreadPool(5);
        CountDownLatch latch = new CountDownLatch(5);

        for (int i = 0; i < 5; i++) {
            final int idx = i;
            testThreads.submit(() -> {
                try {
                    PaymentRequest req = new PaymentRequest(
                            UUID.randomUUID().toString(),         // unique idempotency key
                            alice.getUserId(),
                            bob.getUserId(),
                            Money.of(100.00, "INR"),             // ₹100 each
                            PaymentMethod.WALLET
                    );

                    System.out.println("Thread-" + idx + " initiating payment...");
                    Payment payment = service.initiatePayment(req);
                    System.out.println("Thread-" + idx
                            + " got paymentId: " + payment.getPaymentId()
                            + " | status: " + payment.getStatus());

                    // Publish event for async processing
                    eventBus.publish(new PaymentEvent(
                            payment, req, EventType.PAYMENT_INITIATED
                    ));

                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await(); // wait for all 5 threads to complete

        // ── Test idempotency — same key, second call ───────
        System.out.println("\n── Idempotency test ──");
        String sameKey = UUID.randomUUID().toString();
        PaymentRequest req1 = new PaymentRequest(sameKey,
                alice.getUserId(), bob.getUserId(),
                Money.of(500.00, "INR"), PaymentMethod.WALLET);
        PaymentRequest req2 = new PaymentRequest(sameKey, // SAME key
                alice.getUserId(), bob.getUserId(),
                Money.of(500.00, "INR"), PaymentMethod.WALLET);

        Payment p1 = service.initiatePayment(req1);
        Payment p2 = service.initiatePayment(req2); // must return same payment

        System.out.println("Same payment returned? " +
                p1.getPaymentId().equals(p2.getPaymentId())); // must print: true

        Thread.sleep(2000); // let async notifications drain
        service.shutdown();
        eventBus.shutdown();
        testThreads.shutdown();
        System.out.println("\nDone.");
    }
}
