package LLD.PaymentProcessSystem.services;

public record GatewayResponse(boolean success, String transactionId, String errorMessage) {
    
}
