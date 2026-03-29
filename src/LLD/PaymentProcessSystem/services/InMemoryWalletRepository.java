package LLD.PaymentProcessSystem.services;

import LLD.PaymentProcessSystem.models.Wallet;
import LLD.PaymentProcessSystem.repository.WalletRepository;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

// In-memory implementation — swap with JPA/JDBC in production
public class InMemoryWalletRepository implements WalletRepository {

    // ConcurrentHashMap — safe for concurrent reads and writes
    // Key: userId → Value: Wallet
    private final ConcurrentHashMap<String, Wallet> byUserId   = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Wallet> byWalletId = new ConcurrentHashMap<>();

    @Override
    public void save(Wallet wallet) {
        byUserId.put(wallet.getUserId(),   wallet);
        byWalletId.put(wallet.getWalletId(), wallet);
    }

    @Override
    public Optional<Wallet> findByUserId(String userId) {
        return Optional.ofNullable(byUserId.get(userId));
    }

    @Override
    public Optional<Wallet> findByWalletId(String walletId) {
        return Optional.ofNullable(byWalletId.get(walletId));
    }

}
