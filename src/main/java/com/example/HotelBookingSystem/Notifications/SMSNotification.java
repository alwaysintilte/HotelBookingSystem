package com.example.HotelBookingSystem.Notifications;

import com.example.HotelBookingSystem.Models.Recipient;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

public class SMSNotification implements INotification {
    public NotificationType getType() {
        return NotificationType.SMS;
    }

    public boolean send(String message, Recipient recipient) {
        try{
            JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
            mailSender.setHost("smtp.gmail.com");
            mailSender.setPort(587);
            mailSender.setUsername(" ");
            mailSender.setPassword(" ");

            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            mailSender.setJavaMailProperties(props);

            String smsGateway = recipient.getPhone() + "@sms.mts.by";
            SimpleMailMessage sms = new SimpleMailMessage();
            sms.setTo(smsGateway);
            sms.setSubject("Уведомление от системы бронирования");
            sms.setText(message);

            mailSender.send(sms);
            System.out.println("SMS отправлен для " + recipient.getPhone() + ": " + message);
            return true;
        }
        catch (Exception e){
            System.out.println("Ошибка при отправке email: " + e.getMessage());
            return false;
        }
    }
}
