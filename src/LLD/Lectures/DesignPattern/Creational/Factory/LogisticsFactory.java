package LLD.Lectures.DesignPattern.Creational.Factory;

public class LogisticsFactory {
    public static Logistics selectMode(String mode){
        if(mode == "road")
            return new Road();
        else
            return new Air();
    }
}
