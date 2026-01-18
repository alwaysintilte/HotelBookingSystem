package com.example.HotelBookingSystem.Notifications;

import com.example.HotelBookingSystem.Models.Recipient;
import com.example.HotelBookingSystem.WebSocket.WebSocketHolder;
import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.util.Properties;

public class PushNotification implements INotification {

    public NotificationType getType() {
        return NotificationType.Push;
    }

    public boolean send(String message, Recipient recipient) {
        try{
            SimpMessagingTemplate messagingTemplate = WebSocketHolder.getMessagingTemplate();
            messagingTemplate.convertAndSend("/frontend/notifications-" + recipient.getSessionId(), message);
            System.out.println("Push-уведомление для " + recipient.getName() + ": " + message);
            return true;
        }
        catch (Exception e){
            System.out.println("Ошибка при отправке email: " + e.getMessage());
            return false;
        }
    }
}
