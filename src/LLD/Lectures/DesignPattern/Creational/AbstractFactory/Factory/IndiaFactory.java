package LLD.Lectures.DesignPattern.Creational.AbstractFactory.Factory;

import LLD.Lectures.DesignPattern.Creational.AbstractFactory.Invoice.GSTInvoice;
import LLD.Lectures.DesignPattern.Creational.AbstractFactory.Invoice.Invoice;
import LLD.Lectures.DesignPattern.Creational.AbstractFactory.PaymentGW.PayU;
import LLD.Lectures.DesignPattern.Creational.AbstractFactory.PaymentGW.PaymentGateway;
import LLD.Lectures.DesignPattern.Creational.AbstractFactory.PaymentGW.Razorpay;

public class IndiaFactory implements RegionFactory{
    @Override
    public PaymentGateway createPaymentGateway(String gatewayType) {
        if(gatewayType.equalsIgnoreCase("razorpay")){
            return new Razorpay();
        } else if (gatewayType.equalsIgnoreCase("payu")){
            return new PayU();
        }
        throw new IllegalArgumentException("Unsupported gateway for India: "+ gatewayType);
    }

    @Override
    public Invoice createInvoice() {
        return new GSTInvoice();
    }
}
