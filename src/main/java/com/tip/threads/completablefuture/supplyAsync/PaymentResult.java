package com.tip.threads.completablefuture.supplyAsync;

public class PaymentResult {
    private final String orderId;
    private final String transactionId;
    private final boolean success;

    public PaymentResult(String orderId, String transactionId, boolean success) {
        this.orderId = orderId;
        this.transactionId = transactionId;
        this.success = success;
    }

    public String getOrderId() { return orderId; }
    public String getTransactionId() { return transactionId; }
    public boolean isSuccess() { return success; }

    @Override
    public String toString() {
        return "PaymentResult{orderId='" + orderId + "', transactionId='" + transactionId + "', success=" + success + "}";
    }
}