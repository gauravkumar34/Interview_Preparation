package LLD.PaymentProcessSystem.services;

// Abstracts email, SMS, push notification
public interface NotificationService {
    void notify(String userId, String message);
}
