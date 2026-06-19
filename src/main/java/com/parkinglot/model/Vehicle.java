package com.parkinglot.model;

public class Vehicle {

    private VehicleType vehicleType;
    private String vehicleNumber;
    private String ownerName;
    private String mobileNumber;

    public Vehicle() {}

    public Vehicle(VehicleType vehicleType, String vehicleNumber, String ownerName, String mobileNumber) {
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
        this.mobileNumber = mobileNumber;
    }

    public VehicleType getVehicleType() { return vehicleType; }
    public void setVehicleType(VehicleType vehicleType) { this.vehicleType = vehicleType; }

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }

    @Override
    public String toString() {
        return "Vehicle{vehicleType=" + vehicleType + ", vehicleNumber='" + vehicleNumber + "'}";
    }
}
