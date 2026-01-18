package com.example.HotelBookingSystem.WebSocket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class WebSocketHolder {
    private static SimpMessagingTemplate messagingTemplate;

    @Autowired
    public WebSocketHolder(SimpMessagingTemplate messagingTemplate) {
        WebSocketHolder.messagingTemplate = messagingTemplate;
    }

    public static SimpMessagingTemplate getMessagingTemplate() {
        return messagingTemplate;
    }
}
