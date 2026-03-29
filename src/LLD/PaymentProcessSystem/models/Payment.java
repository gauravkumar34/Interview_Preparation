package LLD.PaymentProcessSystem.models;

import LLD.PaymentProcessSystem.enums.PaymentMethod;
import LLD.PaymentProcessSystem.enums.PaymentStatus;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

// The core domain entity — lives in your DB
public class Payment {

    private final String        paymentId;
    private final String        idempotencyKey;
    private final String        payerId;
    private final String        payeeId;
    private final Money         amount;
    private final PaymentMethod method;
    private volatile PaymentStatus status; // volatile → changes visible across threads
    private final Instant       createdAt;
    private Instant             updatedAt;

    public Payment(PaymentRequest req) {
        this.paymentId      = UUID.randomUUID().toString();
        this.idempotencyKey = req.getIdempotencyKey();
        this.payerId        = req.getPayerId();
        this.payeeId        = req.getPayeeId();
        this.amount         = req.getAmount();
        this.method         = req.getMethod();
        this.status         = PaymentStatus.PENDING;
        this.createdAt      = Instant.now();
        this.updatedAt      = this.createdAt;
    }

    // Only valid transitions — guards the state machine
    public synchronized void markProcessing() {
        if (status != PaymentStatus.PENDING)
            throw new IllegalStateException("Can only process a PENDING payment");
        this.status    = PaymentStatus.PROCESSING;
        this.updatedAt = Instant.now();
    }

    public synchronized void markSuccess() {
        if (status != PaymentStatus.PROCESSING)
            throw new IllegalStateException("Payment not in PROCESSING state");
        this.status    = PaymentStatus.SUCCESS;
        this.updatedAt = Instant.now();
    }

    public synchronized void markFailed() {
        this.status    = PaymentStatus.FAILED;
        this.updatedAt = Instant.now();
    }

    public String        getPaymentId()      { return paymentId; }
    public String        getIdempotencyKey() { return idempotencyKey; }
    public PaymentStatus getStatus()         { return status; }
    public Money         getAmount()         { return amount; }
    public String        getPayerId()        { return payerId; }
    public String        getPayeeId()        { return payeeId; }
}