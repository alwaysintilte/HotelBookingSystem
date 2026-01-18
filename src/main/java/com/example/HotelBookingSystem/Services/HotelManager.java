package com.example.HotelBookingSystem.Services;

import java.util.*;

import com.example.HotelBookingSystem.Models.Booking;
import com.example.HotelBookingSystem.Models.IRoom;
import com.example.HotelBookingSystem.Models.Recipient;
import com.example.HotelBookingSystem.Models.RoomType;
import com.example.HotelBookingSystem.Notifications.*;
import com.example.HotelBookingSystem.Strategies.IPriceStrategy;
import com.example.HotelBookingSystem.Strategies.LongStayDiscountStrategy;
import org.springframework.stereotype.Service;

@Service
public class HotelManager {
    private List<IRoom> rooms = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private NotificationManager notificationManager;
    public HotelManager(NotificationManager notificationManager) {
        this.notificationManager = notificationManager;
        notificationManager.addNotification(new EmailNotification());
        notificationManager.addNotification(new SMSNotification());
        notificationManager.addNotification(new PushNotification());
    }
    public void addRoom(IRoom room) {
        rooms.add(room);
    }
    public void addBooking(Booking booking) {
        bookings.add(booking);
    }
    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }
    public IRoom findRoomByNumber(String roomNumber) {
        for (IRoom room : rooms) {
            if (room.getRoomNumber().equals(roomNumber)) {
                return room;
            }
        }
        return null;
    }
    public List<IRoom> getRooms() {
        return rooms;
    }
    public List<Booking> getBookings() {
        return bookings;
    }
    public Booking findBookingById(String id){
        Booking booking = null;
        for(Booking booking1:bookings){
            if(booking1.getId().equals(id)){
                booking = booking1;
                break;
            }
        }
        return booking;
    }
    public List<IRoom> findAvailableRooms() {
        List<IRoom> availableRooms = new ArrayList<>();
        for (IRoom room : rooms) {
            if (room.isAvailable()) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }
    public List<IRoom> findAvailableRooms(RoomType roomType) {
        List<IRoom> availableRooms = new ArrayList<>();
        for (IRoom room : rooms) {
            if (room.isAvailable() && room.getType() == roomType) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }
    public List<IRoom> findAvailableRooms(Double minPrice, Double maxPrice) {
        List<IRoom> availableRooms = new ArrayList<>();
        for (IRoom room : findAvailableRooms()) {
            double price = room.getBasePrice();
            if (price >= minPrice && price <= maxPrice) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }
    public List<IRoom> findAvailableRooms(int minCapacity) {
        List<IRoom> availableRooms = new ArrayList<>();
        for (IRoom room : findAvailableRooms()) {
            if (room.getCapacity() >= minCapacity) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }
    public List<IRoom> findRooms(boolean ifAvailable, RoomType roomType, Double minPrice, Double maxPrice, Integer minCapacity) {
        List<IRoom> availableRooms;
        if(ifAvailable){
            availableRooms = findAvailableRooms();
        }
        else {
            availableRooms = getRooms();
        }
        if (roomType != null) {
            List<IRoom> newAvailableRooms = new ArrayList<>();
            for (IRoom room : availableRooms) {
                if (room.getType() == roomType) {
                    newAvailableRooms.add(room);
                }
            }
            availableRooms = newAvailableRooms;
        }
        if (minPrice != null && maxPrice != null) {
            List<IRoom> newAvailableRooms = new ArrayList<>();
            for (IRoom room : availableRooms) {
                Double price = room.getBasePrice();
                if (price >= minPrice && price <= maxPrice) {
                    newAvailableRooms.add(room);
                }
            }
            availableRooms = newAvailableRooms;
        }
        if (minCapacity != null) {
            List<IRoom> newAvailableRooms = new ArrayList<>();
            for (IRoom room : availableRooms) {
                if (room.getCapacity() >= minCapacity) {
                    newAvailableRooms.add(room);
                }
            }
            availableRooms = newAvailableRooms;
        }
        return availableRooms;
    }
    public Booking createBooking(String roomNumber, Recipient recipient, Date checkIn, Date checkOut, IPriceStrategy priceStrategy) {
        IRoom room = findRoomByNumber(roomNumber);
        if (room == null) {
            throw new IllegalArgumentException("Комната с номером " + roomNumber + " не найдена");
        }
        if (!room.isAvailable()) {
            throw new IllegalArgumentException("Комната " + roomNumber + " уже занята");
        }
        Booking booking = new Booking(room, recipient, checkIn, checkOut, priceStrategy);
        return notificationManager.applyNotifications(booking, recipient);
    }
    public void showHotelStatus() {
        int totalRooms = rooms.size();
        int availableRooms = findAvailableRooms().size();
        int bookedRooms = totalRooms - availableRooms;

        System.out.println("--- СТАТУС ОТЕЛЯ ---");
        System.out.println("Всего номеров: " + totalRooms);
        System.out.println("Свободных: " + availableRooms);
        System.out.println("Забронированных: " + bookedRooms);
    }
    public Map<RoomType, Integer> getRoomStatistics() {
        Map<RoomType, Integer> stats = new HashMap<>();
        for (IRoom room : findAvailableRooms()) {
            RoomType type = room.getType();
            stats.put(type, stats.getOrDefault(type, 0) + 1);
        }
        return stats;
    }
}
