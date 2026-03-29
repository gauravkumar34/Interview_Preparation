package LLD.ParkingLotSystem.strategy.parking;

import LLD.ParkingLotSystem.entities.ParkingFloor;
import LLD.ParkingLotSystem.entities.ParkingSpot;
import LLD.ParkingLotSystem.vehicle.Vehicle;

import java.util.List;
import java.util.Optional;

public class FarthestFirstStrategy implements ParkingStrategy{
    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingFloor> floorList, Vehicle vehicle) {
        return Optional.empty();
    }
}
