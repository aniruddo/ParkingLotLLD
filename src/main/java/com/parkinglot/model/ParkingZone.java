package com.parkinglot.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingZone {

    private List<ParkingFloor> parkingFloors;
    private Map<SpotType, Integer> capacity;

    public ParkingZone() {
        this.parkingFloors = new ArrayList<ParkingFloor>();
        this.capacity = new HashMap<SpotType, Integer>();
    }

    public List<ParkingFloor> getParkingFloors() {
        return Collections.unmodifiableList(parkingFloors);
    }

    public void addParkingFloor(ParkingFloor floor) {
        parkingFloors.add(floor);
        for (Map.Entry<SpotType, Integer> entry : floor.getParkingCap().entrySet()) {
            SpotType type = entry.getKey();
            int current = capacity.containsKey(type) ? capacity.get(type) : 0;
            capacity.put(type, current + entry.getValue());
        }
    }

    public Map<SpotType, Integer> getCapacity() {
        return Collections.unmodifiableMap(capacity);
    }

    public ParkingSpot getAvailableSpot(SpotType type) {
        for (ParkingFloor floor : parkingFloors) {
            ParkingSpot spot = floor.getAvailableSpot(type);
            if (spot != null) return spot;
        }
        return null;
    }
}
