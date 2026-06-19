package com.parkinglot.model;

import com.parkinglot.operator.HumanOperator;
import com.parkinglot.payment.RazorpayAdapter;
import com.parkinglot.strategy.allocation.RegularAllocationStrategy;
import com.parkinglot.strategy.fee.RegularFeeCalculationStrategy;
import junit.framework.TestCase;

public class ParkingLotTest extends TestCase {

    // ---- helpers ----

    private ParkingLot buildLot() {
        HumanOperator entryOp = new HumanOperator("OP-001", "G-1", "Ravi", "");
        HumanOperator exitOp = new HumanOperator("OP-002", "G-2", "Sunil", "");

        Gate entryGate = new Gate(1, "Entry", GateType.ENTRYGATE, entryOp);
        Gate exitGate = new Gate(2, "Exit", GateType.EXITGATE, exitOp);

        ParkingFloor floor = new ParkingFloor();
        ParkingSlot slot = new ParkingSlot();
        slot.addSpot(new ParkingSpot("C-001", SpotType.COMPACT, floor));
        slot.addSpot(new ParkingSpot("M-001", SpotType.MOTORCYCLE, floor));
        slot.addSpot(new ParkingSpot("L-001", SpotType.LARGE, floor));
        floor.addParkingSlot(slot);

        ParkingZone zone = new ParkingZone();
        zone.addParkingFloor(floor);

        ParkingLot lot = new ParkingLot();
        lot.addParkingZone(zone);
        lot.addEntryGate(entryGate);
        lot.addExitGate(exitGate);
        lot.setFeeCalculationStrategy(new RegularFeeCalculationStrategy());
        lot.setParkingAllocationStrategy(new RegularAllocationStrategy());

        return lot;
    }

    // ---- tests ----

    public void testEntryUsesRegularAllocationStrategy() {
        ParkingLot lot = buildLot();
        Gate entryGate = lot.getEntryGates().get(0);
        OperatorUtility utility = entryGate.getOperatorUtility();

        Vehicle car = new Vehicle(VehicleType.CAR, "MH-12-AA-0001", "Test", "0000000000");
        Ticket ticket = utility.handleEntry(lot, entryGate, car);

        assertNotNull(ticket);
        assertEquals(SpotType.COMPACT, ticket.getParkingSpot().getSpotType());
        assertFalse(ticket.getParkingSpot().isAvailable());
    }

    public void testExitUsesRegularFeeAndMarksPaid() {
        ParkingLot lot = buildLot();
        Gate entryGate = lot.getEntryGates().get(0);
        Gate exitGate = lot.getExitGates().get(0);
        OperatorUtility utility = entryGate.getOperatorUtility();

        Vehicle bike = new Vehicle(VehicleType.MOTORCYCLE, "MH-12-AA-0002", "Test", "0000000000");
        Ticket ticket = utility.handleEntry(lot, entryGate, bike);
        assertNotNull(ticket);

        Bill bill = utility.evaluateBillFromTicket(lot, ticket, exitGate);
        assertNotNull(bill);
        assertTrue(bill.getBillAmount() >= 0);
        assertEquals("UNPAID", bill.getStatus());

        bill = utility.processBillPayment(bill, "UPI");

        assertEquals("PAID", bill.getStatus());
        assertEquals("RAZORPAY_PAID", bill.getPayment().getMode());
        assertTrue(ticket.getParkingSpot().isAvailable());
    }

    public void testPaymentViaRazorpayAdapterDirectly() {
        Payment payment = new Payment("UPI", 40.0);
        boolean result = new RazorpayAdapter().processPayment(payment);
        assertTrue(result);
        assertEquals("RAZORPAY_PAID", payment.getMode());
    }
}
