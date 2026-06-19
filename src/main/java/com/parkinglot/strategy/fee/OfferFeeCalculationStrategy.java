package com.parkinglot.strategy.fee;

import com.parkinglot.model.Ticket;

/**
 * Applies a discount percentage on top of the regular fee calculation.
 * Used during promotions or offer periods.
 */
public class OfferFeeCalculationStrategy implements FeeCalculationStrategy {

    private final FeeCalculationStrategy baseStrategy;
    private final double discountPercent;  // 0–100

    public OfferFeeCalculationStrategy(FeeCalculationStrategy baseStrategy, double discountPercent) {
        this.baseStrategy = baseStrategy;
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateFee(Ticket ticket) {
        double baseFee = baseStrategy.calculateFee(ticket);
        double discount = baseFee * (discountPercent / 100.0);
        return Math.max(0, baseFee - discount);
    }
}

