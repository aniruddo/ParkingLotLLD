package com.parkinglot.model;

import com.parkinglot.strategy.allocation.SpotAllocationStrategy;
import com.parkinglot.strategy.fee.FeeCalculationStrategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Top-level aggregate representing the entire parking lot.
 */
public class ParkingLot {

    private List<ParkingZone> parkingZones;
    private List<Gate> entryGates;
    private List<Gate> exitGates;
    private Map<SpotType, Integer> lotCapacity;
    private FeeCalculationStrategy feeCalculationStrategy;
    private List<SpotType> allowedSpotTypes;
    private SpotAllocationStrategy parkingAllocationStrategy;
    private boolean operationStatus;

    public ParkingLot() {
        this.parkingZones = new ArrayList<ParkingZone>();
        this.entryGates = new ArrayList<Gate>();
        this.exitGates = new ArrayList<Gate>();
        this.lotCapacity = new HashMap<SpotType, Integer>();
        this.allowedSpotTypes = new ArrayList<SpotType>();
        this.operationStatus = true;
    }

    // ---- Zones ----
    public List<ParkingZone> getParkingZones() {
        return Collections.unmodifiableList(parkingZones);
    }

    public void addParkingZone(ParkingZone zone) {
        parkingZones.add(zone);
        for (Map.Entry<SpotType, Integer> entry : zone.getCapacity().entrySet()) {
            SpotType type = entry.getKey();
            int current = lotCapacity.containsKey(type) ? lotCapacity.get(type) : 0;
            lotCapacity.put(type, current + entry.getValue());
        }
    }

    // ---- Gates ----
    public List<Gate> getEntryGates() { return Collections.unmodifiableList(entryGates); }
    public void addEntryGate(Gate gate) { entryGates.add(gate); }

    public List<Gate> getExitGates() { return Collections.unmodifiableList(exitGates); }
    public void addExitGate(Gate gate) { exitGates.add(gate); }

    // ---- Capacity ----
    public Map<SpotType, Integer> getLotCapacity() { return Collections.unmodifiableMap(lotCapacity); }

    // ---- Strategies ----
    public FeeCalculationStrategy getFeeCalculationStrategy() { return feeCalculationStrategy; }
    public void setFeeCalculationStrategy(FeeCalculationStrategy strategy) { this.feeCalculationStrategy = strategy; }

    public SpotAllocationStrategy getParkingAllocationStrategy() { return parkingAllocationStrategy; }
    public void setParkingAllocationStrategy(SpotAllocationStrategy strategy) { this.parkingAllocationStrategy = strategy; }

    // ---- Allowed spot types ----
    public List<SpotType> getAllowedSpotTypes() { return Collections.unmodifiableList(allowedSpotTypes); }
    public void addAllowedSpotType(SpotType type) { allowedSpotTypes.add(type); }

    // ---- Operation status ----
    public boolean isOperationStatus() { return operationStatus; }
    public void setOperationStatus(boolean operationStatus) { this.operationStatus = operationStatus; }

    // ---- Convenience: allocate a spot using the configured strategy ----
    public ParkingSpot allocateSpot(Vehicle vehicle) {
        if (parkingAllocationStrategy == null) {
            throw new IllegalStateException("No ParkingAllocationStrategy configured.");
        }
        return parkingAllocationStrategy.allocateSpot(vehicle, this);
    }

    // ---- Convenience: compute fee using the configured strategy ----
    public double computeFee(Ticket ticket) {
        if (feeCalculationStrategy == null) {
            throw new IllegalStateException("No FeeCalculationStrategy configured.");
        }
        return feeCalculationStrategy.calculateFee(ticket);
    }
}
