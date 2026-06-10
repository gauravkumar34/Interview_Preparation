package LLD.Lectures.DesignPattern.Creational.AbstractFactory.PaymentGW;

public class PayU  implements PaymentGateway {
    @Override
    public void processPayment(double amount) {
        System.out.println("Payment via payu in India" + amount);
    }
}