package LLD.ParkingLotSystem.strategy.fee;

import LLD.ParkingLotSystem.entities.ParkingTicket;

public class FlatRateFeeStrategy implements FeeStrategy{
    @Override
    public double calculateFee(ParkingTicket parkingTicket) {
        return 0;
    }
}
