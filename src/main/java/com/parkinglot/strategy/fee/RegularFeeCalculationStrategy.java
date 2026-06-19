package com.parkinglot.strategy.fee;

import com.parkinglot.model.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Charges a flat hourly rate. First hour is free; subsequent hours are charged at RATE_PER_HOUR.
 */
public class RegularFeeCalculationStrategy implements FeeCalculationStrategy {

    private static final double RATE_PER_HOUR = 20.0;  // e.g. ₹20 per hour

    @Override
    public double calculateFee(Ticket ticket) {
        if (ticket == null || ticket.getEntryTime() == null) {
            return 0.0;
        }
        LocalDateTime exitTime = LocalDateTime.now();
        long minutes = Duration.between(ticket.getEntryTime(), exitTime).toMinutes();
        long hours = (long) Math.ceil(minutes / 60.0);
        return Math.max(0, hours) * RATE_PER_HOUR;
    }
}

