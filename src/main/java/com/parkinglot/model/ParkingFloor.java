package com.parkinglot.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingFloor {

    private List<ParkingSlot> parkingSlots;
    private Map<SpotType, Integer> parkingCap;

    public ParkingFloor() {
        this.parkingSlots = new ArrayList<ParkingSlot>();
        this.parkingCap = new HashMap<SpotType, Integer>();
    }

    public List<ParkingSlot> getParkingSlots() {
        return Collections.unmodifiableList(parkingSlots);
    }

    public void addParkingSlot(ParkingSlot slot) {
        parkingSlots.add(slot);
        // Rebuild cap summary
        for (Map.Entry<SpotType, List<ParkingSpot>> entry : slot.getParkingSpots().entrySet()) {
            SpotType type = entry.getKey();
            int current = parkingCap.containsKey(type) ? parkingCap.get(type) : 0;
            parkingCap.put(type, current + entry.getValue().size());
        }
    }

    public Map<SpotType, Integer> getParkingCap() {
        return Collections.unmodifiableMap(parkingCap);
    }

    public ParkingSpot getAvailableSpot(SpotType type) {
        for (ParkingSlot slot : parkingSlots) {
            ParkingSpot spot = slot.getAvailableSpot(type);
            if (spot != null) return spot;
        }
        return null;
    }

    public int getAvailableCount(SpotType type) {
        int total = 0;
        for (ParkingSlot slot : parkingSlots) {
            total += slot.getAvailableCount(type);
        }
        return total;
    }
}
