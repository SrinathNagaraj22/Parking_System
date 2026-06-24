package Entities;

import Enums.VehicleType;
import Strategy.*;

import java.util.List;

public class ParkingLot {
    private static ParkingLot instance;
    private List<ParkingFloor> parkingFloors;
    private SpotAllocationStrategy strategy;

    private ParkingLot(List<ParkingFloor> parkingFloors, SpotAllocationStrategy strategy) {
        this.parkingFloors = parkingFloors;
        this.strategy = strategy;
    }
    public static ParkingLot getInstance(List<ParkingFloor> parkingFloors, SpotAllocationStrategy strategy) {
        if (instance == null) {
            instance = new ParkingLot(parkingFloors, strategy);
        }
        return instance;
    }

    public Ticket parkVehicle(Vehicle vehicle) {

        ParkingSpot spot = strategy.findASpot(parkingFloors, vehicle);

        if (spot != null) {
            spot.parkVehicle(vehicle);

            return new Ticket(
                    vehicle,
                    spot,
                    generateTicketId(),
                    System.currentTimeMillis(),
                    0
            );
        }

        return null;
    }

    public long unparkVehicle(Ticket ticket) {
        ticket.setExitTime(System.currentTimeMillis());
        PricingStrategy pricingStrategy = null;
        VehicleType vehicleType = ticket.getVehicle().getVehicle_Type();
        if (vehicleType == VehicleType.Bike) {
            pricingStrategy = new BikePricingStrategy();
        } else if (vehicleType == VehicleType.Car) {
            pricingStrategy = new CarPricingStrategy();
        } else if (vehicleType == VehicleType.Truck) {
            pricingStrategy = new TruckPricingStrategy();
        }
        assert pricingStrategy != null;
        long fee = pricingStrategy.calculateFees(ticket);
        ParkingSpot spot = ticket.getParkingSpot();
        spot.removeVehicle();
        return fee;
    }

    private int generateTicketId() {
        return (int) (Math.random() * 10000);
    }

    private String getCurrentTime() {
        return String.valueOf(System.currentTimeMillis());
    }
}
