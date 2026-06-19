# ParkingLotLLD

A minimal Java parking-lot domain model based on the provided layout title (`ParkingLot`).

## Implemented classes

- `ParkingLot` - top-level aggregate for zones and park/unpark operations.
- `ParkingZone` - groups floors.
- `ParkingFloor` - manages a list of spots.
- `ParkingSpot` - validates compatibility and occupancy.
- `Vehicle` and `VehicleType` - vehicle data and fit rules.
- `ParkingAssignment` - returned when park/unpark succeeds.

## Quick try

```powershell
mvn test
mvn -q exec:java -Dexec.mainClass="com.example.App"
```

If `exec:java` is not configured in your Maven setup, run the app from your IDE using `com.example.App`.

