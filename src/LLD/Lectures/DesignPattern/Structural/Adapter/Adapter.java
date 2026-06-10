package LLD.Lectures.DesignPattern.Structural.Adapter;

// Target Interface:
// Standard interface expected by the CheckoutService
interface PaymentGateway {
    void pay(String orderId, double amount);
}
class PayUPayment implements PaymentGateway{

    @Override
    public void pay(String orderId, double amount) {
        System.out.println("Payment via payu orderid"+orderId+"    "+amount);
    }
}

class RazorpayAPI {
    void makePayment(String invoiceId, double amountInRupees){
        System.out.println("Paid Rs." + amountInRupees + " using Razorpay for invoice: " + invoiceId);
    }
}

class RazorpayAdaptor implements PaymentGateway{
    private RazorpayAPI razorpayAPI;
    RazorpayAdaptor(){
        razorpayAPI = new RazorpayAPI();
    }

    @Override
    public void pay(String orderId, double amount) {
        razorpayAPI.makePayment(orderId, amount);
    }
}
// Client Class:
// Uses PaymentGateway interface to process payments
class CheckoutService {
    private PaymentGateway paymentGateway;

    // Constructor injection for dependency inversion
    public CheckoutService(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    // Business logic to perform checkout
    public void checkout(String orderId, double amount) {
        paymentGateway.pay(orderId, amount);
    }
}
public class Adapter {
    public static void main(String[] args) {
        // Using razorpay payment gateway adapter to process payment
        CheckoutService checkoutService =
                new CheckoutService(new RazorpayAdaptor());

        checkoutService.checkout("12", 1780);
    }
}
