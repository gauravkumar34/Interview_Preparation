package LLD.Lectures.DesignPattern.Creational.AbstractFactory.Factory;

import LLD.Lectures.DesignPattern.Creational.AbstractFactory.Invoice.Invoice;
import LLD.Lectures.DesignPattern.Creational.AbstractFactory.PaymentGW.PaymentGateway;

public interface RegionFactory {
    PaymentGateway createPaymentGateway(String gatewayType);
    Invoice createInvoice();
}
