package com.parkinglot.payment;

import com.parkinglot.model.Payment;

/**
 * Adapter for PayU payment gateway.
 */
public class PayUAdapter implements GatewayAdapter {

    @Override
    public boolean processPayment(Payment payment) {
        // Integration point: call PayU SDK / REST API here.
        System.out.println("[PayUAdapter] Processing payment of ₹" + payment.getAmount()
                + " via mode=" + payment.getMode());
        // Simulate success
        payment.setMode("PAYU_PAID");
        return true;
    }
}

