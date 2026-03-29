package LLD.ParkingLotSystem.strategy.fee;

import LLD.ParkingLotSystem.entities.ParkingTicket;

public interface FeeStrategy {
    double calculateFee(ParkingTicket parkingTicket);
}
