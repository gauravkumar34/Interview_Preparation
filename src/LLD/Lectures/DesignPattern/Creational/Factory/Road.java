package LLD.Lectures.DesignPattern.Creational.Factory;

public class Road implements Logistics{

    @Override
    public void send(){
        System.out.println("Send via ROAD!!!");
    }
}
