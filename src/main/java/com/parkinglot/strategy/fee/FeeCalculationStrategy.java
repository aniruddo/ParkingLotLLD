package com.parkinglot.strategy.fee;

import com.parkinglot.model.Ticket;

/**
 * Strategy interface for computing parking fees.
 * Implementations: RegularFeeCalculationStrategy, WeeklyFeeCalculationStrategy, OfferFeeCalculationStrategy.
 */
public interface FeeCalculationStrategy {

    /**
     * Calculate the fee for the given ticket (using entry time vs. exit time).
     *
     * @param ticket the parking ticket
     * @return total fee in currency units
     */
    double calculateFee(Ticket ticket);
}

