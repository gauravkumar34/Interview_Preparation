package LLD.UberMultithreading.services;

import LLD.UberMultithreading.models.Driver;
import LLD.UberMultithreading.models.Ride;
import LLD.UberMultithreading.models.Rider;
import LLD.UberMultithreading.registry.DriverRegistry;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class RideMatchingService {

    private final DriverRegistry driverRegistry;
    private final ConcurrentHashMap<String, Ride> activeRides = new ConcurrentHashMap<>();

    public RideMatchingService(DriverRegistry driverRegistry){
        this.driverRegistry = driverRegistry;
    }

    public Ride requestRide(Rider rider){

        Driver driver = driverRegistry.getAvailableDriver();

        if(driver == null){
//            throw new NoDriverAvailableException("No drivers available");
        }

        Ride ride = new Ride(
                UUID.randomUUID().toString(),
                rider,
                driver
        );

        activeRides.put(ride.getRideId(), ride);

        return ride;
    }

    public void completeRide(String rideId){

        Ride ride = activeRides.remove(rideId);

        if(ride == null){
            throw new IllegalArgumentException("Ride not found");
        }

        driverRegistry.makeDriverAvailable(
                ride.getDriver().getDriverId()
        );
    }
}
