package LLD.Lectures.DesignPattern.Creational.AbstractFactory.PaymentGW;

public class Razorpay implements PaymentGateway{
    @Override
    public void processPayment(double amount){
        System.out.println("Payment via razorpay in India"+ amount);
    }
}
