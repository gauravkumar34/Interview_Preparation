package LLD.UberMultithreading.services;

import LLD.UberMultithreading.models.Driver;
import LLD.UberMultithreading.models.Location;
import LLD.UberMultithreading.registry.DriverRegistry;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

public class DriverSelectionStrategy {
    final DriverRegistry driverRegistry;
    public DriverSelectionStrategy(DriverRegistry driverRegistry){
        this.driverRegistry = driverRegistry;
    }

    Driver findNearestDriver(Location riderLocation){
        List<Driver> availableDrivers = driverRegistry.getAllAvailableDrivers();
        Driver nearest = null;
        double minDistance = Double.MAX_VALUE;
        for(Driver d : availableDrivers){
            double dist = distance(d.getLocation(),riderLocation);
            if(dist < minDistance){
                minDistance = dist;
                nearest = d;
            }
        }
        return nearest;
    }
    private double distance(Location driverLocation,Location riderLocation){
        final double EARTH_RADIUS_KM = 6371.0; // Earth's radius in kilometers

        double latDistance = Math.toRadians(driverLocation.getLatitude() - riderLocation.getLatitude());
        double lonDistance = Math.toRadians(driverLocation.getLongitude() - riderLocation.getLongitude());

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(driverLocation.getLatitude())) * Math.cos(Math.toRadians( riderLocation.getLatitude()))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS_KM * c; // Distance in kilometers
    }

}
