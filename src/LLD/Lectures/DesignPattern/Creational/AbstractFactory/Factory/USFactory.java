package LLD.Lectures.DesignPattern.Creational.AbstractFactory.Factory;

import LLD.Lectures.DesignPattern.Creational.AbstractFactory.Invoice.GSTInvoice;
import LLD.Lectures.DesignPattern.Creational.AbstractFactory.Invoice.Invoice;
import LLD.Lectures.DesignPattern.Creational.AbstractFactory.Invoice.USInvoice;
import LLD.Lectures.DesignPattern.Creational.AbstractFactory.PaymentGW.*;

public class USFactory implements RegionFactory{
    @Override
    public PaymentGateway createPaymentGateway(String gatewayType) {
        if(gatewayType.equalsIgnoreCase("stripe")){
            return new Stripe();
        } else if (gatewayType.equalsIgnoreCase("paypal")){
            return new Paypal();
        }
        throw new IllegalArgumentException("Unsupported gateway for USA: "+ gatewayType);
    }

    @Override
    public Invoice createInvoice() {
        return new USInvoice();
    }
}
