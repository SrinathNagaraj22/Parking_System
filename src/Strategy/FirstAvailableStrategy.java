package Strategy;

import Entities.ParkingFloor;
import Entities.ParkingSpot;
import Entities.Vehicle;

import java.util.List;

public class FirstAvailableStrategy implements SpotAllocationStrategy {
    @Override
    public ParkingSpot findASpot(List<ParkingFloor> floors, Vehicle vehicle) {
        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.findAvailableSpot(vehicle);
            if (spot != null) {
                return spot;
            }
        }
        return null;
    }
}