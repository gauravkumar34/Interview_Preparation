package LLD.ParkingLotSystem.entities;

import LLD.ParkingLotSystem.vehicle.Vehicle;
import LLD.ParkingLotSystem.vehicle.VehicleSize;

public class ParkingSpot {
    private final String spotId;
    private boolean isOccupied;
    private Vehicle parkedVehicle;
    private final VehicleSize spotSize;

    public ParkingSpot(String spotId, VehicleSize spotSize){
        this.spotSize = spotSize;
        this.spotId = spotId;
    }

    public String getSpotId() {
        return spotId;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public VehicleSize getSpotSize() {
        return spotSize;
    }

    public synchronized boolean isAvailable(){
        return !isOccupied;
    }

    public boolean isOccupied(){
        return isOccupied;
    }

    public synchronized void parkVehicle(Vehicle vehicle){
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
    }

    public synchronized void unParkVehicle(){
        this.parkedVehicle = null;
        this.isOccupied = false;
    }

    public boolean canFirVehicle(Vehicle vehicle){
        if(isOccupied) return false;

        switch (vehicle.getSize()){
            case SMALL:
                return spotSize == VehicleSize.SMALL;
            case MEDIUM:
                return spotSize == VehicleSize.MEDIUM;
            case LARGE:
                return spotSize == VehicleSize.LARGE;
            default:
                return false;

        }
    }
}
