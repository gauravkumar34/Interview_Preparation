package LLD.Lectures.DesignPattern.Creational.Factory;

public class LogisticsServices {
    public void selectMode(String mode){
        Logistics factory = LogisticsFactory.selectMode(mode);
        factory.send();
    }

    public static void main(String[] args) {
        LogisticsServices services = new LogisticsServices();
        services.selectMode("road");
        services.selectMode("air");

    }
}
