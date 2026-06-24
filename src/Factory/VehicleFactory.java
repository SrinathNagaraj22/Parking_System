package Factory;

import Entities.Vehicle;
import Enums.VehicleType;

public class VehicleFactory {
    public static Vehicle createVehicle(String number, VehicleType vehicle_Type) {
        if (vehicle_Type.equals(VehicleType.Bike)) {
            return new Vehicle(number, VehicleType.Bike);
        }
        else if (vehicle_Type.equals(VehicleType.Car)) {
            return new Vehicle(number, VehicleType.Car);
        }
        else if (vehicle_Type.equals(VehicleType.Truck)) {
            return new Vehicle(number, VehicleType.Truck);
        }

        return null;
    }
}
