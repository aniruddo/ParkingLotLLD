package com.parkinglot.model;

import com.parkinglot.operator.Operator;

/**
 * Bill generated at the exit gate for a parking session.
 */
public class Bill {

    private Ticket ticket;
    private Gate exitGate;
    private double billAmount;
    private String status;   // e.g. UNPAID, PAID
    private Operator operator;
    private Payment payment;

    public Bill() {}

    public Ticket getTicket() { return ticket; }
    public void setTicket(Ticket ticket) { this.ticket = ticket; }

    public Gate getExitGate() { return exitGate; }
    public void setExitGate(Gate exitGate) { this.exitGate = exitGate; }

    public double getBillAmount() { return billAmount; }
    public void setBillAmount(double billAmount) { this.billAmount = billAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Operator getOperator() { return operator; }
    public void setOperator(Operator operator) { this.operator = operator; }

    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }

    @Override
    public String toString() {
        return "Bill{amount=" + billAmount + ", status='" + status + "', ticketId=" +
               (ticket != null ? ticket.getTicketId() : "null") + "}";
    }
}

