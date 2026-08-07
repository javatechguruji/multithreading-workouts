package com.tip.threads.completablefuture.supplyAsync;

import java.util.concurrent.CompletableFuture;

public class SupplyAsyncDemo {
    public static void main(String[] args) {
        System.out.println("SupplyAsyncDemo::main() started::"+Thread.currentThread().getName());
        CompletableFuture<PaymentResult> paymentFuture = CompletableFuture.supplyAsync(()->{
           return new PaymentService().processPayment("ORD-123", 100.0);
        });
        System.out.println("SupplyAsyncDemo::main() completed::"+Thread.currentThread().getName());

        PaymentResult result =  paymentFuture.join();
        System.out.println("SupplyAsyncDemo::All work done::"+result);
    }
}
