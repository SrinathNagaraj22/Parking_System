package Entities;

import java.util.List;

public class ParkingFloor {
    List<ParkingSpot> spots;
    int floor_Number;

    public ParkingFloor(List<ParkingSpot> spots, int floor_Number) {
        this.spots = spots;
        this.floor_Number = floor_Number;
    }

    public ParkingSpot findAvailableSpot(Vehicle vehicle) {
        for (ParkingSpot Spot : spots) {
            if (Spot.canFitVehicle(vehicle)) {
                return Spot;
            }
        }
        return null;
    }
}
