package com.parkinglot.strategy.allocation;

import com.parkinglot.model.ParkingLot;
import com.parkinglot.model.ParkingSpot;
import com.parkinglot.model.Vehicle;

/**
 * Abstract strategy for allocating a ParkingSpot to an incoming vehicle.
 */
public abstract class SpotAllocationStrategy {

    /**
     * Allocate the best available ParkingSpot for the given vehicle in the given lot.
     *
     * @param vehicle    the vehicle that needs a spot
     * @param parkingLot the lot to search in
     * @return the allocated ParkingSpot, or null if none available
     */
    public abstract ParkingSpot allocateSpot(Vehicle vehicle, ParkingLot parkingLot);
}

