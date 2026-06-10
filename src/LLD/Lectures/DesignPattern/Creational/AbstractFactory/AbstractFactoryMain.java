package LLD.Lectures.DesignPattern.Creational.AbstractFactory;

import LLD.Lectures.DesignPattern.Creational.AbstractFactory.Factory.IndiaFactory;
import LLD.Lectures.DesignPattern.Creational.AbstractFactory.Factory.USFactory;

public class AbstractFactoryMain {
    public static void main(String[] args) {
        // Using Razorpay in India
        CheckoutService indiaCheckout = new CheckoutService(new IndiaFactory(), "razorpay");
        indiaCheckout.completeOrder(1999.0);

        System.out.println("---");

        // Using PayPal in US
        CheckoutService usCheckout = new CheckoutService(new USFactory(), "paypal");
        usCheckout.completeOrder(49.99);
    }
}
