package LLD.PaymentProcessSystem.enums;

// Every payment lives in exactly one of these states at any moment
public enum PaymentStatus {
    PENDING,    // just created, not yet processed
    PROCESSING, // sent to gateway, awaiting response
    SUCCESS,    // gateway confirmed
    FAILED,     // gateway rejected or timeout
    REFUNDED    // reversed after success
}

