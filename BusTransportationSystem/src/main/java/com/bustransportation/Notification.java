
package com.bustransportation;

import java.time.LocalDateTime;

public class Notification {
    private int notificationID;
    private String message;
    private LocalDateTime dateTime;
    private String type;

    public Notification(int notificationID, String message,LocalDateTime dateTime, String type) {
        this.notificationID = notificationID;
        this.message = message;
        this.dateTime = dateTime;
        this.type = type;
    }

    public void sendNotification() {
        System.out.println("Notification sent: " + message);
    }

    public int getNotificationID() {
        return notificationID;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getType() {
        return type;
    }
}