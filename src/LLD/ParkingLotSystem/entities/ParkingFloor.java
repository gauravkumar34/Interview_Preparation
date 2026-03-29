package LLD.ParkingLotSystem.entities;

import java.util.*;

public class ParkingFloor {
    private final int floorNumber;
    private final Map<String, ParkingSpot> spots;
    public ParkingFloor(int floorNumber){
        this.floorNumber = floorNumber;
        spots = new HashMap<>();
    }

    public void addSpot(ParkingSpot spot){
        spots.put(spot.getSpotId(), spot);
    }
}
