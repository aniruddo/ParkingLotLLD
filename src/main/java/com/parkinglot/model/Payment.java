package com.parkinglot.model;

/**
 * Holds payment mode and amount for a parking session.
 */
public class Payment {

    private String mode;   // e.g. CASH, CARD, UPI
    private double amount;

    public Payment() {}

    public Payment(String mode, double amount) {
        this.mode = mode;
        this.amount = amount;
    }

    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    @Override
    public String toString() {
        return "Payment{mode='" + mode + "', amount=" + amount + "}";
    }
}

