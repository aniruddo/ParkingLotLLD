package com.parkinglot.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ParkingSlot groups ParkingSpots by SpotType within a floor section.
 * It maps each SpotType to its list of spots and tracks capacity per type.
 */
public class ParkingSlot {

    private Map<SpotType, List<ParkingSpot>> parkingSpots;
    private Map<SpotType, Integer> parkingCap;

    public ParkingSlot() {
        this.parkingSpots = new HashMap<SpotType, List<ParkingSpot>>();
        this.parkingCap = new HashMap<SpotType, Integer>();
    }

    public Map<SpotType, List<ParkingSpot>> getParkingSpots() {
        return parkingSpots;
    }

    public void setParkingSpots(Map<SpotType, List<ParkingSpot>> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }

    public Map<SpotType, Integer> getParkingCap() {
        return parkingCap;
    }

    public void setParkingCap(Map<SpotType, Integer> parkingCap) {
        this.parkingCap = parkingCap;
    }

    public void addSpot(ParkingSpot spot) {
        SpotType type = spot.getSpotType();
        parkingSpots.computeIfAbsent(type, k -> new ArrayList<ParkingSpot>()).add(spot);
        parkingCap.put(type, parkingSpots.get(type).size());
    }

    public ParkingSpot getAvailableSpot(SpotType type) {
        List<ParkingSpot> spots = parkingSpots.get(type);
        if (spots != null) {
            for (ParkingSpot spot : spots) {
                if (spot.isAvailable()) {
                    return spot;
                }
            }
        }
        return null;
    }

    public int getAvailableCount(SpotType type) {
        List<ParkingSpot> spots = parkingSpots.get(type);
        if (spots == null) return 0;
        int count = 0;
        for (ParkingSpot spot : spots) {
            if (spot.isAvailable()) count++;
        }
        return count;
    }
}

