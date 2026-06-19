package com.parkinglot.strategy.allocation;

import com.parkinglot.model.ParkingLot;
import com.parkinglot.model.ParkingSpot;
import com.parkinglot.model.ParkingZone;
import com.parkinglot.model.SpotType;
import com.parkinglot.model.Vehicle;
import com.parkinglot.model.VehicleType;

/**
 * Default allocation strategy: maps each VehicleType to its preferred SpotType
 * and picks the first available spot of that type across zones/floors.
 */
public class RegularAllocationStrategy extends SpotAllocationStrategy {

    private final SpotType compactType = SpotType.COMPACT;
    private final SpotType largeType   = SpotType.LARGE;
    private final SpotType motoType    = SpotType.MOTORCYCLE;

    @Override
    public ParkingSpot allocateSpot(Vehicle vehicle, ParkingLot parkingLot) {
        SpotType preferred = resolveSpotType(vehicle.getVehicleType());
        for (ParkingZone zone : parkingLot.getParkingZones()) {
            ParkingSpot spot = zone.getAvailableSpot(preferred);
            if (spot != null) {
                spot.setAvailabilityStatus(false);
                return spot;
            }
        }
        return null;
    }

    private SpotType resolveSpotType(VehicleType vehicleType) {
        if (vehicleType == null) return compactType;
        switch (vehicleType) {
            case MOTORCYCLE: return motoType;
            case CAR:        return compactType;
            case VAN:        return largeType;
            case TRUCK:      return largeType;
            default:         return compactType;
        }
    }
}

