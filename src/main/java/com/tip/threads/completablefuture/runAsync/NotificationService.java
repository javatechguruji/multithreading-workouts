package com.tip.threads.completablefuture.runAsync;

public class NotificationService {
    public void sendNotification(String userEmail,String message){
        System.out.println("NotificationService::sendNotification():: Request Received"
                +Thread.currentThread().getName());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("NotificationService::sendNotification():: Request Completed"
                +Thread.currentThread().getName());
    }
}
