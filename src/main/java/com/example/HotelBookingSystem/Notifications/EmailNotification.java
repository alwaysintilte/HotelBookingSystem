package com.example.HotelBookingSystem.Notifications;

import com.example.HotelBookingSystem.Models.Recipient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Component;

import java.util.Properties;

public class EmailNotification implements INotification {
    public NotificationType getType() {
        return NotificationType.Email;
    }

    public boolean send(String message, Recipient recipient) {
        try{
            JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
            mailSender.setHost("smtp.gmail.com");
            mailSender.setPort(587);
            mailSender.setUsername("lol@gmail.com");
            mailSender.setPassword("lol");

            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            mailSender.setJavaMailProperties(props);

            SimpleMailMessage email = new SimpleMailMessage();
            email.setTo(recipient.getEmail());
            email.setSubject("Уведомление от системы бронирования");
            email.setText(message);

            mailSender.send(email);
            System.out.println("Email отправлен для " + recipient.getEmail() + ": " + message);
            return true;
        }
        catch (Exception e){
            System.out.println("Ошибка при отправке email: " + e.getMessage());
            return false;
        }
    }
}
