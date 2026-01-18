package com.example.HotelBookingSystem.Models;

import com.example.HotelBookingSystem.Notifications.NotificationType;

import java.util.List;

public class Recipient {
    private String email;
    private String phone;
    private String name;
    private String sessionId;
    private List<NotificationType> notifications;

    public Recipient(String name, String email, String phone, List<NotificationType> notifications) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.notifications = notifications;

        this.sessionId=name.trim().toLowerCase().replace(" ", "_")+phone.trim().toLowerCase();
    }

    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getName() { return name; }
    public List<NotificationType> getNotifications() {
        return notifications;
    }
    public String getSessionId() {
        return sessionId;
    }
}
