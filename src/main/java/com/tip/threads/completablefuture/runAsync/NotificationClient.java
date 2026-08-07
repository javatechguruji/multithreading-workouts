package com.tip.threads.completablefuture.runAsync;

import java.util.concurrent.CompletableFuture;

public class NotificationClient {
    public static void main(String[] args) {
        System.out.println("NotificationClient::main() started::"+Thread.currentThread().getName());
        CompletableFuture<Void> notificationFuture = CompletableFuture.runAsync(()->{new NotificationService().
                sendNotification("haneef@gmail.com","Hello");});
        System.out.println("NotificationClient::main() completed::"+Thread.currentThread().getName());

        //Hold Main Thread for demo
        notificationFuture.join();

        System.out.println("NotificationClient::All work done::"+Thread.currentThread().getName());
    }
}
