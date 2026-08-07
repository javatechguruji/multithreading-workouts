package com.tip.threads.completablefuture.supplyAsync;

public class PaymentService {

    // simulate payment call (returns value)
    public PaymentResult processPayment(String orderId, double amount) {
        System.out.println("[PaymentService] Charging payment... Thread: "
                + Thread.currentThread().getName());

        try {
            Thread.sleep(3000); // simulate payment gateway delay
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // mock success
        return new PaymentResult(orderId, "TXN-999", true);
    }
}