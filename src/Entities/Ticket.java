package Entities;

public class Ticket {
    Vehicle vehicle;
    ParkingSpot parkingSpot;
    int ticketId;
    long entryTime;
    long exitTime;

    public Ticket(Vehicle vehicle, ParkingSpot parkingSpot, int ticketId, long entryTime, long exitTime) {
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.ticketId = ticketId;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(long entryTime) {
        this.entryTime = entryTime;
    }

    public long getExitTime() {
        return exitTime;
    }

    public void setExitTime(long exitTime) {
        this.exitTime = exitTime;
    }
}
