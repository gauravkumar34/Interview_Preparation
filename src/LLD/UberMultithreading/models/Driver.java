package LLD.UberMultithreading.models;

import java.util.concurrent.atomic.AtomicBoolean;

public class Driver {
    private String driverId;
    private Location location;
    private AtomicBoolean availability = new AtomicBoolean(true);

    public AtomicBoolean getAvailability(){
        return availability;
    }

    public Driver(String driverId, Location location) {
        this.driverId = driverId;
        this.location = location;
//        this.available =available;
    }

    public String getDriverId() {
        return driverId;
    }

    public void setDriverId(String driverId) {
        this.driverId = driverId;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

}
