package LLD.PaymentProcessSystem.models;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class Wallet {

    private final String walletId;
    private final String userId;
    private final AtomicLong balanceInPaise; // store as integer, e.g. ₹10.50 = 1050

    public Wallet(String userId, long initialBalancePaise) {
        this.walletId       = UUID.randomUUID().toString();
        this.userId         = userId;
        this.balanceInPaise = new AtomicLong(initialBalancePaise);
    }

    // Returns true if debit succeeded, false if insufficient funds
    // compareAndSet ensures atomicity — no two threads can debit simultaneously
    public boolean debit(long amountPaise) {
        while (true) {
            long current = balanceInPaise.get();
            if (current < amountPaise) return false; // insufficient funds
            if (balanceInPaise.compareAndSet(current, current - amountPaise)) {
                return true; // CAS succeeded — exactly one thread wins
            }
            // CAS failed → another thread changed balance; retry
        }
    }

    public void credit(long amountPaise) {
        balanceInPaise.addAndGet(amountPaise); // atomic — no CAS needed for add
    }

    public BigDecimal getBalanceAsRupees() {
        return BigDecimal.valueOf(balanceInPaise.get())
                .divide(BigDecimal.valueOf(100));
    }

    public String getWalletId()   { return walletId; }
    public String getUserId()     { return userId; }
}