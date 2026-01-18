package com.example.HotelBookingSystem.Models;

import com.example.HotelBookingSystem.Notifications.INotification;
import com.example.HotelBookingSystem.Strategies.IPriceStrategy;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class Booking {
    private String id;
    private IRoom room;
    private Recipient recipient;
    private Date checkIn;
    private Date checkOut;
    private IPriceStrategy priceStrategy;
    private List<INotification> notifications = new ArrayList<>();

    public Booking(IRoom room, Recipient recipient, Date checkIn, Date checkOut, IPriceStrategy priceStrategy) {
        id = UUID.randomUUID().toString();;
        this.room = room;
        this.recipient = recipient;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.priceStrategy = priceStrategy;
    }

    public String getId() {
        return id;
    }

    public Recipient getRecipient() {
        return recipient;
    }

    public double getTotalPrice() {
        long diff = checkOut.getTime() - checkIn.getTime();
        int days = (int) (diff / (1000 * 60 * 60 * 24));
        return priceStrategy.calculatePrice(room.getBasePrice(), days, checkIn);
    }

    public void confirm()
    {
        room.setAvailable(false);
        notify("Бронь подтверждена для номера " + room.getRoomNumber() + ". Стоимость: " + getTotalPrice() + " руб.");
    }

    public void cancel()
    {
        room.setAvailable(true);
        notify("Бронь отменена для номера " + room.getRoomNumber());
    }

    public void addNotification(INotification notification){
        notifications.add(notification);
    }
    public void removeNotification(INotification notification){
        notifications.remove(notification);
    }

    private void notify(String message)
    {
        for (INotification notification : notifications) {
            notification.send(message, recipient);
        }
    }

    public IRoom getRoom() {
        return room;
    }

    public Date getCheckIn() {
        return checkIn;
    }

    public Date getCheckOut() {
        return checkOut;
    }
}
