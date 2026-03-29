package LLD.UberMultithreading.registry;

import LLD.UberMultithreading.models.Driver;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

public class DriverRegistry {
    private final ConcurrentHashMap<String, Driver> drivers =  new ConcurrentHashMap<>();
    private final ConcurrentLinkedQueue<Driver> availableDrivers = new ConcurrentLinkedQueue<>();
    public  DriverRegistry(){

    }
    public void registerDriver(Driver driver){
        drivers.put(driver.getDriverId(),driver);
    }

    public void makeDriverAvailable(String driverId){
        Driver driver = drivers.get(driverId);
        if(driver != null && driver.getAvailability().compareAndSet(false, true)){
//            driver.setAvailable();
            availableDrivers.add(driver);
        }
    }
    public List<Driver> getAllAvailableDrivers(){
        return new ArrayList<>(availableDrivers);
    }
    public Driver getAvailableDriver(){
        while(true){

            Driver driver = availableDrivers.poll();

            if(driver == null){
                return null;
            }

            if(driver.getAvailability().compareAndSet(true, false)){
                return driver;
            }
        }
    }
}
