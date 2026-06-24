package Entities;

import Enums.VehicleType;

public class Vehicle {
    String vehicle_Number;
    VehicleType vehicle_Type;

    public Vehicle(String vehicle_Number, VehicleType vehicle_Type) {
        this.vehicle_Number = vehicle_Number;
        this.vehicle_Type = vehicle_Type;
    }

    public VehicleType getVehicle_Type() {
        return vehicle_Type;
    }

    public void setVehicle_Type(VehicleType vehicle_Type) {
        this.vehicle_Type = vehicle_Type;
    }

    public String getVehicle_Number() {
        return vehicle_Number;
    }

    public void setVehicle_Number(String vehicle_Number) {
        this.vehicle_Number = vehicle_Number;
    }


}
