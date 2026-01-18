package com.example.HotelBookingSystem.Notifications;

import com.example.HotelBookingSystem.Models.Recipient;

public interface INotification {
    boolean send(String message, Recipient recipient);
    NotificationType getType();
}
