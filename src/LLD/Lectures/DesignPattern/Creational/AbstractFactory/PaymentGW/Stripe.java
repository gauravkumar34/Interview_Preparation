package LLD.Lectures.DesignPattern.Creational.AbstractFactory.PaymentGW;

public class Stripe implements PaymentGateway{
    @Override
    public void processPayment(double amount){
        System.out.println("Payment via Stripe in US"+ amount);
    }
}
