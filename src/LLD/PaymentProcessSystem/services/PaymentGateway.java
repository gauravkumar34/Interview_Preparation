package LLD.PaymentProcessSystem.services;

import LLD.PaymentProcessSystem.models.Payment;

// Abstracts Razorpay, Stripe, PayU — swap without changing business logic
public interface PaymentGateway {
    GatewayResponse process(Payment payment);
}
