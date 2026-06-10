package LLD.Lectures.DesignPattern.Creational.AbstractFactory.Invoice;

public class GSTInvoice implements Invoice{
    @Override
    public void printInvoice() {
        System.out.println("GST Invoice!!!!");
    }
}
