package LLD.UberMultithreading;

import LLD.UberMultithreading.models.Driver;
import LLD.UberMultithreading.models.Location;
import LLD.UberMultithreading.models.Ride;
import LLD.UberMultithreading.models.Rider;
import LLD.UberMultithreading.registry.DriverRegistry;
import LLD.UberMultithreading.services.RideMatchingService;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    private static final Random RANDOM = new Random();
    public static void main(String[] args) {
        DriverRegistry registerDriver = new DriverRegistry();
        RideMatchingService rideMatchingService = new RideMatchingService(registerDriver);
        CountDownLatch latch = new CountDownLatch(20);
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 20; i++) {

            executor.submit(() -> {
                Driver driver = new Driver(UUID.randomUUID().toString(), randomLocation());
                registerDriver.registerDriver(driver);
                registerDriver.makeDriverAvailable(driver.getDriverId());
            });

            executor.submit(() -> {
                Rider rider = new Rider(UUID.randomUUID().toString(), randomLocation());

                Ride ride = rideMatchingService.requestRide(rider);

                if (ride != null) {
                    System.out.println(Thread.currentThread().getName() +
                            " Ride assigned: " + ride.getRideId());
                } else {
                    System.out.println("No ride assigned");
                }
            });
        }
        executor.shutdown();
    }

    private static Location randomLocation() {
//        Random random = new Random();

        double latitude = -90 + (180 * RANDOM.nextDouble());
        double longitude = -180 + (360 * RANDOM.nextDouble());

        return new Location(latitude, longitude);
    }
}
