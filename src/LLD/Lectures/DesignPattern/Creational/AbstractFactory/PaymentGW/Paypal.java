package LLD.Lectures.DesignPattern.Creational.AbstractFactory.PaymentGW;

public class Paypal implements PaymentGateway{
    @Override
    public void processPayment(double amount){
        System.out.println("Payment via paypal in US"+ amount);
    }
}
