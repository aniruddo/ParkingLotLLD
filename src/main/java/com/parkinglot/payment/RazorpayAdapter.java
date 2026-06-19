package com.parkinglot.payment;

import com.parkinglot.model.Payment;

/**
 * Adapter for Razorpay payment gateway.
 */
public class RazorpayAdapter implements GatewayAdapter {

    @Override
    public boolean processPayment(Payment payment) {
        // Integration point: call Razorpay SDK / REST API here.
        System.out.println("[RazorpayAdapter] Processing payment of ₹" + payment.getAmount()
                + " via mode=" + payment.getMode());
        // Simulate success
        payment.setMode("RAZORPAY_PAID");
        return true;
    }
}

