import Entities.*;
import Enums.SpaceType;
import Enums.VehicleType;
import Factory.VehicleFactory;
import Strategy.FirstAvailableStrategy;
import Strategy.SpotAllocationStrategy;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        // Create Parking Spots
        List<ParkingSpot> spots = new ArrayList<>();
        spots.add(new ParkingSpot(SpaceType.Small, false, 1, null));
        spots.add(new ParkingSpot(SpaceType.Small, false, 2, null));
        spots.add(new ParkingSpot(SpaceType.Medium, false, 3, null));
        spots.add(new ParkingSpot(SpaceType.Medium, false, 4, null));
        spots.add(new ParkingSpot(SpaceType.Large, false, 5, null));

        // Create Floor
        ParkingFloor floor = new ParkingFloor(spots, 1);
        List<ParkingFloor> floors = new ArrayList<>();
        floors.add(floor);

        // Spot Allocation Strategy
        SpotAllocationStrategy strategy = new FirstAvailableStrategy();
        // Parking Lot Singleton
        ParkingLot parkingLot = ParkingLot.getInstance(floors, strategy);
        // Create Vehicle
        Vehicle vehicle = VehicleFactory.createVehicle("TN09AW1023", VehicleType.Bike);
        // Park Vehicle
        Ticket ticket = parkingLot.parkVehicle(vehicle);
        if (ticket == null) {
            System.out.println("No Parking Available");
            return;
        }
        System.out.println("Vehicle Parked. Ticket ID : " + ticket.getTicketId());
        // Simulate parking duration
        Thread.sleep(5000);
        long fee = parkingLot.unparkVehicle(ticket);
        System.out.println("Vehicle Unparked");
        System.out.println("Parking Fee : " + fee);
    }
}