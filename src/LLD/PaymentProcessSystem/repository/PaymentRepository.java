package LLD.PaymentProcessSystem.repository;

import LLD.PaymentProcessSystem.models.Payment;

import java.util.Optional;

// Abstracts MySQL, Postgres, in-memory — swap for testing
public interface PaymentRepository {
    void   save(Payment payment);
    Optional<Payment> findById(String paymentId);
    Optional<Payment> findByIdempotencyKey(String key); // critical for idempotency
}
