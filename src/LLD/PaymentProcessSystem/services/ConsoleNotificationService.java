package LLD.PaymentProcessSystem.services;

// ── MOCK NOTIFICATION ──────────────────────────────────────
public class ConsoleNotificationService implements NotificationService {
    @Override
    public void notify(String userId, String message) {
        System.out.printf("  [NOTIFY → %s]: %s%n", userId, message);
    }
}
