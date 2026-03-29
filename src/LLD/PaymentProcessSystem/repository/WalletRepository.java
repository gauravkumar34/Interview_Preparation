package LLD.PaymentProcessSystem.repository;

import LLD.PaymentProcessSystem.models.Wallet;

import java.util.Optional;

public interface WalletRepository {
    void           save(Wallet wallet);
    Optional<Wallet> findByUserId(String userId);
    Optional<Wallet> findByWalletId(String walletId);
}
