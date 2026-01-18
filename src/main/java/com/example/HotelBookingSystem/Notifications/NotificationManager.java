package com.example.HotelBookingSystem.Notifications;

import com.example.HotelBookingSystem.Models.Booking;
import com.example.HotelBookingSystem.Models.Recipient;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NotificationManager {
    private List<INotification> notifications = new ArrayList<INotification>();

    public void addNotification(INotification notification) {
        notifications.add(notification);
    }
    public Booking applyNotifications(Booking booking, Recipient recipient){
        for (NotificationType notification: recipient.getNotifications()) {
            booking.addNotification(getNotificationByType(notification));
        }
        return booking;
    }
    public INotification getNotificationByType(NotificationType type){
        for (INotification notification: notifications) {
            if(notification.getType().equals(type)){
                return notification;
            }
        }
        throw new IllegalArgumentException("Неправильный формат уведомления");
    }
    public void broadcastToRecipients(String message, List<Recipient> recipients){
        for (Recipient recipient: recipients) {
            broadcastToRecipient(message, recipient);
        }
    }
    public void broadcastToRecipient(String message, Recipient recipient){
        for (NotificationType notification: recipient.getNotifications()) {
            getNotificationByType(notification).send(message, recipient);
        }
    }
}