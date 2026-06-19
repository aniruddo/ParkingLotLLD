package com.parkinglot.strategy.fee;

import com.parkinglot.model.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Charges a reduced weekly flat rate instead of an hourly rate.
 * Suitable for vehicles that park for more than 7 days.
 */
public class WeeklyFeeCalculationStrategy implements FeeCalculationStrategy {

    private static final double WEEKLY_RATE = 1500.0;  // e.g. ₹1500 per week
    private static final double DAILY_RATE = 250.0;    // partial weeks charged daily

    @Override
    public double calculateFee(Ticket ticket) {
        if (ticket == null || ticket.getEntryTime() == null) {
            return 0.0;
        }
        LocalDateTime exitTime = LocalDateTime.now();
        long totalMinutes = Duration.between(ticket.getEntryTime(), exitTime).toMinutes();
        long days = (long) Math.ceil(totalMinutes / (60.0 * 24));
        long weeks = days / 7;
        long remainingDays = days % 7;
        return (weeks * WEEKLY_RATE) + (remainingDays * DAILY_RATE);
    }
}

