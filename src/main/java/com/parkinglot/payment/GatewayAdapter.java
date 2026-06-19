package com.parkinglot.payment;

import com.parkinglot.model.Payment;

/**
 * Adapter interface for third-party payment gateways.
 * Implementations: RazorpayAdapter, PayUAdapter.
 */
public interface GatewayAdapter {

    /**
     * Process the given payment via the specific gateway.
     *
     * @param payment the payment details
     * @return true if the payment was successful, false otherwise
     */
    boolean processPayment(Payment payment);
}

