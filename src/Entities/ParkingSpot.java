package Entities;

import Enums.SpaceType;
import Enums.VehicleType;

public class ParkingSpot {
    SpaceType spaceType;
    boolean isOccupied;
    int spotId;
    Vehicle vehicle;
    public ParkingSpot(SpaceType spaceType, boolean isOccupied, int spotId, Vehicle vehicle) {
        this.spaceType = spaceType;
        this.isOccupied = isOccupied;
        this.spotId = spotId;
        this.vehicle = vehicle;
    }
    public boolean canFitVehicle(Vehicle vehicle) {
        if (isOccupied) return false;
        VehicleType type = vehicle.vehicle_Type;
        if (type == VehicleType.Bike) {
            return true; // bike fits in all
        }
        if (type == VehicleType.Car) {
            return (spaceType == SpaceType.Medium || spaceType == SpaceType.Large);
        }
        if (type == VehicleType.Truck) {
            return (spaceType == SpaceType.Large);
        }
        return false;
    }
    public boolean parkVehicle(Vehicle vehicle) {
        if (!canFitVehicle(vehicle)) {
            return false;
        }
        this.vehicle = vehicle;
        this.isOccupied = true;
        return true;
    }
    public boolean removeVehicle() {
        if (!isOccupied) {
            return false;
        }
        this.vehicle = null;
        this.isOccupied = false;
        return true;
    }
}
