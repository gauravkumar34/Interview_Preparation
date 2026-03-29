package LLD.UberMultithreading.models;

public class Rider {
    private String riderId;
    private Location pickupLocation;

    public Rider(String riderId, Location pickupLocation) {
        this.riderId = riderId;
        this.pickupLocation = pickupLocation;
    }

    public String getRiderId() {
        return riderId;
    }

    public void setRiderId(String riderId) {
        this.riderId = riderId;
    }

    public Location getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(Location pickupLocation) {
        this.pickupLocation = pickupLocation;
    }
}
