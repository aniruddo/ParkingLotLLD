package com.parkinglot.model;

import com.parkinglot.operator.Operator;
import com.parkinglot.payment.GatewayAdapter;
import com.parkinglot.payment.RazorpayAdapter;
import com.parkinglot.strategy.allocation.RegularAllocationStrategy;
import com.parkinglot.strategy.fee.RegularFeeCalculationStrategy;

import java.time.LocalDateTime;
import java.util.UUID;

public class OperatorUtility {

    private GatewayAdapter gatewayAdapter;
    private String defaultPaymentMode;

    public OperatorUtility() {
        this.gatewayAdapter = new RazorpayAdapter();
        this.defaultPaymentMode = "UPI";
    }

    public void setGatewayAdapter(GatewayAdapter gatewayAdapter) {
        this.gatewayAdapter = gatewayAdapter;
    }

    public void setDefaultPaymentMode(String defaultPaymentMode) {
        this.defaultPaymentMode = defaultPaymentMode;
    }

    // Entry flow: allocate via RegularAllocationStrategy and generate ticket.
    public Ticket handleEntry(ParkingLot parkingLot, Gate entryGate, Vehicle vehicle) {
        if (!parkingLot.isOperationStatus()) {
            return null;
        }
        ParkingSpot spot = new RegularAllocationStrategy().allocateSpot(vehicle, parkingLot);
        if (spot == null) {
            return null;
        }
        return generateTicket(entryGate, spot, entryGate.getOperator());
    }

    // Exit step-1: evaluate fee via RegularFeeCalculationStrategy and return bill.
    public Bill evaluateBillFromTicket(ParkingLot parkingLot, Ticket ticket, Gate exitGate) {
        if (!parkingLot.isOperationStatus()) {
            Bill failedBill = generateBilling(ticket, exitGate, exitGate.getOperator(), 0.0);
            failedBill.setStatus("FAILED");
            failedBill.getPayment().setMode("NA");
            return failedBill;
        }

        double amount = new RegularFeeCalculationStrategy().calculateFee(ticket);
        return generateBilling(ticket, exitGate, exitGate.getOperator(), amount);
    }

    // Exit step-2: take evaluated bill + payment mode and process payment.
    public Bill processBillPayment(Bill bill, String paymentMode) {
        if (bill == null || bill.getPayment() == null) {
            return bill;
        }

        String modeToUse = (paymentMode == null || paymentMode.trim().isEmpty())
                ? defaultPaymentMode
                : paymentMode;

        bill.getPayment().setMode(modeToUse);
        boolean success = gatewayAdapter.processPayment(bill.getPayment());
        bill.setStatus(success ? "PAID" : "FAILED");

        Ticket ticket = bill.getTicket();
        if (success && ticket != null && ticket.getParkingSpot() != null) {
            ticket.getParkingSpot().setAvailabilityStatus(true);
        }
        return bill;
    }

    public Ticket generateTicket(Gate gate, ParkingSpot spot, Operator operator) {
        Ticket ticket = new Ticket();
        ticket.setTicketId(UUID.randomUUID().toString());
        ticket.setEntryTime(LocalDateTime.now());
        ticket.setGate(gate);
        ticket.setParkingSpot(spot);
        ticket.setOperator(operator);

        spot.setAvailabilityStatus(false);
        return ticket;
    }

    public Bill generateBilling(Ticket ticket, Gate exitGate, Operator operator, double amount) {
        Payment payment = new Payment();
        payment.setAmount(amount);
        payment.setMode("PENDING");

        Bill bill = new Bill();
        bill.setTicket(ticket);
        bill.setExitGate(exitGate);
        bill.setBillAmount(amount);
        bill.setStatus("UNPAID");
        bill.setOperator(operator);
        bill.setPayment(payment);

        return bill;
    }
}
