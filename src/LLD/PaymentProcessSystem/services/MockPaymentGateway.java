package LLD.PaymentProcessSystem.services;

import LLD.PaymentProcessSystem.models.Payment;

public class MockPaymentGateway implements PaymentGateway{
    private int callCount = 0;

    @Override
    public GatewayResponse process(Payment payment) {
        callCount++;
        // Simulate: first 2 calls fail, 3rd succeeds (tests retry logic)
        if (callCount < 3) {
            System.out.println("  [Gateway] Attempt " + callCount + " FAILED (simulated)");
            return new GatewayResponse(false, null, "Gateway timeout");
        }
        System.out.println("  [Gateway] Attempt " + callCount + " SUCCESS");
        return new GatewayResponse(true, "TXN-" + System.currentTimeMillis(), null);
    }
}
