package LLD.Lectures.DesignPattern.Creational.singleton;

public class Main {
    public static void main(String[] args) throws InterruptedException{
//        PaymentGateway paymentGateway = PaymentGateway.getPaymentGatewayInstance();
//        paymentGateway.processPayment("ORDER-101", 499.99);
//
//        PaymentGateway paymentGateway1 = PaymentGateway.getPaymentGatewayInstance();
//        paymentGateway1.processPayment("ORDER-102",1299.50);

//        System.out.println("Same Instance ? " + ( paymentGateway== paymentGateway1) );
        Runnable paymentTask = () -> {
            PaymentGateway paymentGateway = PaymentGateway.getPaymentGatewayInstance();
            System.out.println(Thread.currentThread().getName()
            + " Instance Hash ID : " +
                    paymentGateway.hashCode()
                );
            paymentGateway.processPayment(" ORDER-" + Thread.currentThread().getId(),999.99);
        };
            Thread t1 = new Thread(paymentTask, "Thread-1");
            Thread t2 = new Thread(paymentTask, "Thread-2");
            Thread t3 = new Thread(paymentTask, "Thread-3");
            Thread t4 = new Thread(paymentTask, "Thread-4");
            Thread t5 = new Thread(paymentTask, "Thread-5");

            t1.start();
            t2.start();
            t3.start();
            t4.start();
            t5.start();



    }
}
