package LLD.Lectures.DesignPattern.Creational.AbstractFactory.Invoice;

public class USInvoice implements Invoice{
    @Override
    public void printInvoice() {
        System.out.println("US invoice!!!!");
    }
}
