package com.example;

import com.parkinglot.model.*;
import com.parkinglot.operator.HumanOperator;
import com.parkinglot.strategy.allocation.RegularAllocationStrategy;
import com.parkinglot.strategy.fee.RegularFeeCalculationStrategy;

public class App {

    public static void main(String[] args) {

        ParkingLot lot = buildLot();
        Vehicle car = new Vehicle(VehicleType.CAR, "MH-12-AB-1234", "Aniruddh", "9876543210");

        Gate entryGate = lot.getEntryGates().get(0);
        OperatorUtility utility = entryGate.getOperatorUtility();

        Ticket ticket = utility.handleEntry(lot, entryGate, car);
        if (ticket == null) {
            System.out.println("Entry denied: no suitable spot or lot is closed.");
            return;
        }

        System.out.println("Ticket issued : " + ticket);
        System.out.println("Allocated spot: " + ticket.getParkingSpot().getSlotId());

        Gate exitGate = lot.getExitGates().get(0);
        Bill bill = utility.evaluateBillFromTicket(lot, ticket, exitGate);
        bill = utility.processBillPayment(bill, "UPI");

        System.out.println("Bill amount   : " + bill.getBillAmount());
        System.out.println("Payment mode  : " + bill.getPayment().getMode());
        System.out.println("Payment status: " + bill.getStatus());
        System.out.println("Spot released : " + ticket.getParkingSpot().isAvailable());
    }

    private static ParkingLot buildLot() {
        HumanOperator entryOp = new HumanOperator("OP-001", "G-ENTRY-1", "Ravi", "Shift:Morning");
        HumanOperator exitOp = new HumanOperator("OP-002", "G-EXIT-1", "Sunil", "Shift:Morning");

        Gate entryGate = new Gate(1, "Main Entry", GateType.ENTRYGATE, entryOp);
        Gate exitGate = new Gate(2, "Main Exit", GateType.EXITGATE, exitOp);

        ParkingFloor floor = new ParkingFloor();
        ParkingSlot slot = new ParkingSlot();
        slot.addSpot(new ParkingSpot("C-001", SpotType.COMPACT, floor));
        slot.addSpot(new ParkingSpot("C-002", SpotType.COMPACT, floor));
        slot.addSpot(new ParkingSpot("L-001", SpotType.LARGE, floor));
        slot.addSpot(new ParkingSpot("M-001", SpotType.MOTORCYCLE, floor));
        floor.addParkingSlot(slot);

        ParkingZone zone = new ParkingZone();
        zone.addParkingFloor(floor);

        ParkingLot lot = new ParkingLot();
        lot.addParkingZone(zone);
        lot.addEntryGate(entryGate);
        lot.addExitGate(exitGate);
        lot.addAllowedSpotType(SpotType.COMPACT);
        lot.addAllowedSpotType(SpotType.LARGE);
        lot.addAllowedSpotType(SpotType.MOTORCYCLE);

        // Lot still keeps configurable strategies; utility now explicitly uses regular strategies.
        lot.setFeeCalculationStrategy(new RegularFeeCalculationStrategy());
        lot.setParkingAllocationStrategy(new RegularAllocationStrategy());

        return lot;
    }
}
