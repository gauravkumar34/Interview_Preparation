package LLD.ParkingLotSystem.strategy.fee;

import LLD.ParkingLotSystem.entities.ParkingTicket;

public class VehicleBasedFeeStrategy implements  FeeStrategy{
    @Override
    public double calculateFee(ParkingTicket parkingTicket) {
        return 0;
    }
}
