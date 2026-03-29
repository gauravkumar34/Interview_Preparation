package LLD.UberMultithreading.models;

public class Ride {
    private final String rideId;
    private final Rider rider;
    private final Driver driver;

    public Ride(String rideId, Rider rider, Driver driver){
        this.rideId = rideId;
        this.rider = rider;
        this.driver = driver;
    }
    public String getRideId() {
        return rideId;
    }

    public Rider getRider() {
        return rider;
    }

    public Driver getDriver() {
        return driver;
    }

}
