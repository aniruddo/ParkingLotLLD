package com.parkinglot.model;

import com.parkinglot.operator.Operator;

import java.time.LocalDateTime;

/**
 * Issued to a vehicle on entry; holds the gate, spot, operator and entry time.
 */
public class Ticket {

    private String ticketId;
    private LocalDateTime entryTime;
    private Gate gate;
    private ParkingSpot parkingSpot;
    private Operator operator;

    public Ticket() {}

    public String getTicketId() { return ticketId; }
    public void setTicketId(String ticketId) { this.ticketId = ticketId; }

    public LocalDateTime getEntryTime() { return entryTime; }
    public void setEntryTime(LocalDateTime entryTime) { this.entryTime = entryTime; }

    public Gate getGate() { return gate; }
    public void setGate(Gate gate) { this.gate = gate; }

    public ParkingSpot getParkingSpot() { return parkingSpot; }
    public void setParkingSpot(ParkingSpot parkingSpot) { this.parkingSpot = parkingSpot; }

    public Operator getOperator() { return operator; }
    public void setOperator(Operator operator) { this.operator = operator; }

    @Override
    public String toString() {
        return "Ticket{ticketId='" + ticketId + "', entryTime=" + entryTime +
               ", spot=" + (parkingSpot != null ? parkingSpot.getSlotId() : "null") + "}";
    }
}

