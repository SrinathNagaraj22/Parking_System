package Strategy;

import Entities.ParkingFloor;
import Entities.ParkingSpot;
import Entities.Vehicle;

import java.util.List;

public interface SpotAllocationStrategy {
    ParkingSpot findASpot(List<ParkingFloor> parkingFloors, Vehicle vehicle);
}
