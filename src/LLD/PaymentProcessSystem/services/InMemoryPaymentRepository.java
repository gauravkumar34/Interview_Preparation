package LLD.PaymentProcessSystem.services;

import LLD.PaymentProcessSystem.models.Payment;
import LLD.PaymentProcessSystem.repository.PaymentRepository;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryPaymentRepository implements PaymentRepository {
    // ConcurrentHashMap — thread-safe reads/writes across all payment threads
    private final ConcurrentHashMap<String, Payment> byId  = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Payment> byKey = new ConcurrentHashMap<>();

    @Override
    public void save(Payment p) {
        byId.put(p.getPaymentId(), p);
        byKey.put(p.getIdempotencyKey(), p);
    }

    @Override
    public Optional<Payment> findById(String id) {
        return Optional.ofNullable(byId.get(id));
    }

    @Override
    public Optional<Payment> findByIdempotencyKey(String key) {
        return Optional.ofNullable(byKey.get(key));
    }
}

