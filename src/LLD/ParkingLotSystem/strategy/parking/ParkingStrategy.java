package LLD.ParkingLotSystem.strategy.parking;

import LLD.ParkingLotSystem.entities.ParkingFloor;
import LLD.ParkingLotSystem.entities.ParkingSpot;
import LLD.ParkingLotSystem.vehicle.Vehicle;

import java.util.*;

public interface ParkingStrategy {
    Optional<ParkingSpot> findSpot(List<ParkingFloor> floorList, Vehicle vehicle);
}
