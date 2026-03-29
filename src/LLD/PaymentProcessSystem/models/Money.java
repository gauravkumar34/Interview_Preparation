package LLD.PaymentProcessSystem.models;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;


// Immutable — value objects must NEVER be mutated
public class Money {
    private final BigDecimal amount;
    private final Currency currency;

    public Money(BigDecimal amount, Currency currency){
        if(amount.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        this.amount = amount;
        this.currency = currency;
    }

    // Factory method — clean AP000000000 .
    //                                                                   I
    public static Money of(double amount, String currencyCode) {
        return new Money(
                BigDecimal.valueOf(amount),
                Currency.getInstance(currencyCode)
        );
    }

    public Money add(Money other) {
        assertSameCurrency(other);
        return new Money(this.amount.add(other.amount), this.currency);
    }

    public boolean isGreaterThan(Money other) {
        assertSameCurrency(other);
        return this.amount.compareTo(other.amount) > 0;
    }
    private void assertSameCurrency(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new IllegalArgumentException("Currency mismatch");
        }
    }

    public BigDecimal getAmount() { return amount; }
    public Currency getCurrency()  { return currency; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money m)) return false;
        return amount.compareTo(m.amount) == 0 && currency.equals(m.currency);
    }

    @Override public int hashCode() { return Objects.hash(amount, currency); }
    @Override public String toString() { return currency.getSymbol() + " " + amount; }
}
