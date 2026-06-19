package com.parkinglot.model;

public class ParkingSpot {

    private SpotType spotType;
    private ParkingFloor parkingFloor;
    private String slotId;
    private boolean availabilityStatus; // true = available

    public ParkingSpot() {}

    public ParkingSpot(String slotId, SpotType spotType, ParkingFloor parkingFloor) {
        this.slotId = slotId;
        this.spotType = spotType;
        this.parkingFloor = parkingFloor;
        this.availabilityStatus = true;
    }

    public SpotType getSpotType() { return spotType; }
    public void setSpotType(SpotType spotType) { this.spotType = spotType; }

    public ParkingFloor getParkingFloor() { return parkingFloor; }
    public void setParkingFloor(ParkingFloor parkingFloor) { this.parkingFloor = parkingFloor; }

    public String getSlotId() { return slotId; }
    public void setSlotId(String slotId) { this.slotId = slotId; }

    public boolean isAvailable() { return availabilityStatus; }
    public void setAvailabilityStatus(boolean availabilityStatus) { this.availabilityStatus = availabilityStatus; }

    @Override
    public String toString() {
        return "ParkingSpot{slotId='" + slotId + "', spotType=" + spotType + ", available=" + availabilityStatus + "}";
    }
}
