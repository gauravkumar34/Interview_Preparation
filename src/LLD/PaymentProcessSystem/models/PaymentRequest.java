package LLD.PaymentProcessSystem.models;

import LLD.PaymentProcessSystem.enums.PaymentMethod;

import java.util.Objects;

// What the client sends us
public class PaymentRequest {
    private final String idempotencyKey; // client-generated UUID — prevents double charge
    private final String payerId;
    private final String payeeId;
    private final Money amount;
    private final PaymentMethod method;

    public PaymentRequest(String idempotencyKey, String payerId,
                          String payeeId, Money amount, PaymentMethod method) {
        this.idempotencyKey = Objects.requireNonNull(idempotencyKey);
        this.payerId = payerId;
        this.payeeId = payeeId;
        this.amount = amount;
        this.method = method;
    }

    // getters...
    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    public String getPayerId() {
        return payerId;
    }

    public String getPayeeId() {
        return payeeId;
    }

    public Money getAmount() {
        return amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }
}
