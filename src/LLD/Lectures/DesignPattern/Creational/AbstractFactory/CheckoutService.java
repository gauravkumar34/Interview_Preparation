package LLD.Lectures.DesignPattern.Creational.AbstractFactory;

import LLD.Lectures.DesignPattern.Creational.AbstractFactory.Factory.RegionFactory;
import LLD.Lectures.DesignPattern.Creational.AbstractFactory.Invoice.Invoice;
import LLD.Lectures.DesignPattern.Creational.AbstractFactory.PaymentGW.PaymentGateway;

public class CheckoutService {
    private PaymentGateway paymentGateway;
    private Invoice invoice;
    private String gatewayType;

    public CheckoutService(RegionFactory factory, String gatewayType){
        this.gatewayType = gatewayType;
        this.paymentGateway = factory.createPaymentGateway(gatewayType);
        this.invoice = factory.createInvoice();
    }

    public void completeOrder(double amount){
        paymentGateway.processPayment(amount);
        invoice.printInvoice();
    }
}
