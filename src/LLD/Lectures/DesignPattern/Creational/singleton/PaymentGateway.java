package LLD.Lectures.DesignPattern.Creational.singleton;

import java.time.Instant;
//@SingleTone
public class PaymentGateway {
    private static volatile PaymentGateway paymentGatewayInstance;
    private PaymentGateway(){
        System.out.println("Initializing one Instance : I1:" + Instant.now());
    }

//    Double locking Mechanism
    public synchronized static PaymentGateway getPaymentGatewayInstance(){
        if(paymentGatewayInstance == null){ // Double locking mechanism
            synchronized (PaymentGateway.class){
                if(paymentGatewayInstance == null){
                    paymentGatewayInstance = new PaymentGateway();
                }
            }
        }
        return paymentGatewayInstance;
    }

    public void processPayment(String orderId, double amount){
        System.out.println(" Processing the amount of : " +  amount + " against the order id : " + orderId);
    }

}

























