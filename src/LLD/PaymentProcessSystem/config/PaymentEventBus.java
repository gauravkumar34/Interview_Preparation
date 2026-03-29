package LLD.PaymentProcessSystem.config;

import java.util.concurrent.*;

public class PaymentEventBus {
    // Bounded blocking queue = backpressure built in
    // If full, producer threads WAIT — they don't crash or lose events
    private final BlockingQueue<PaymentEvent> eventQueue =
            new LinkedBlockingQueue<>(5000);

    private final ExecutorService consumers;
    private volatile boolean running = true;

    public PaymentEventBus(int consumerCount) {
        this.consumers = Executors.newFixedThreadPool(consumerCount);

        // Start N consumer threads — each pulls events off the queue
        for (int i = 0; i < consumerCount; i++) {
            consumers.submit(this::consumeLoop);
        }
    }

    // ── PRODUCER (HTTP thread calls this) ──────────────────
    public void publish(PaymentEvent event) {
        try {
            // offer with timeout — don't block HTTP thread forever
            boolean accepted = eventQueue.offer(event, 2, TimeUnit.SECONDS);
            if (!accepted) {
                // Queue full — apply backpressure / return 429 to client
                throw new RuntimeException("Payment system overloaded, try later");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // ── CONSUMER LOOP (runs on dedicated thread) ───────────
    private void consumeLoop() {
        while (running || !eventQueue.isEmpty()) {
            try {
                // poll with timeout — don't spin-wait burning CPU
                PaymentEvent event = eventQueue.poll(1, TimeUnit.SECONDS);
                if (event != null) {
                    handleEvent(event);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    // ── EVENT HANDLER ──────────────────────────────────────
    private void handleEvent(PaymentEvent event) {
        switch (event.type()) {
            case PAYMENT_INITIATED -> {
                System.out.println("[EVENT] Payment initiated: "
                        + event.payment().getPaymentId());
                // trigger gateway call, update DB, etc.
            }
            case PAYMENT_SUCCESS -> {
                System.out.println("[EVENT] Payment succeeded: "
                        + event.payment().getPaymentId());
                // send receipt, update ledger, etc.
            }
            case PAYMENT_FAILED -> {
                System.out.println("[EVENT] Payment failed: "
                        + event.payment().getPaymentId());
                // trigger rollback, alert ops team, etc.
            }
            case REFUND_REQUESTED -> {
                System.out.println("[EVENT] Refund requested: "
                        + event.payment().getPaymentId());
            }
        }
    }

    public void shutdown() throws InterruptedException {
        running = false;
        consumers.shutdown();
        consumers.awaitTermination(10, TimeUnit.SECONDS);
    }
}
