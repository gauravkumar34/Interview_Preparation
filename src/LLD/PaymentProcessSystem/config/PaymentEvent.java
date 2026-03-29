package LLD.PaymentProcessSystem.config;

import LLD.PaymentProcessSystem.enums.EventType;
import LLD.PaymentProcessSystem.models.Payment;
import LLD.PaymentProcessSystem.models.PaymentRequest;

public record PaymentEvent(
        Payment payment,
        PaymentRequest request,
        EventType type
) {
}
