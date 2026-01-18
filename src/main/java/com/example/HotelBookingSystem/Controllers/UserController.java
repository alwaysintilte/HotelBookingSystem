package com.example.HotelBookingSystem.Controllers;

import com.example.HotelBookingSystem.Models.*;
import com.example.HotelBookingSystem.Notifications.NotificationType;
import com.example.HotelBookingSystem.Services.HotelManager;
import com.example.HotelBookingSystem.Services.StrategyService;
import com.example.HotelBookingSystem.Strategies.IPriceStrategy;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    private HotelManager hotelManager;
    private StrategyService strategyService;
    public UserController(HotelManager hotelManager, StrategyService strategyService){
        this.hotelManager = hotelManager;
        this.strategyService = strategyService;
    }
    @PostMapping("/createbooking")
    public Map<String, Object> createBooking(@RequestBody Map<String, Object> bookingData) throws ParseException {
            String roomNumber = (String) bookingData.get("roomNumber");
            String checkInStr = (String) bookingData.get("checkIn");
            String checkOutStr = (String) bookingData.get("checkOut");
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date checkIn = dateFormat.parse(checkInStr);
            Date checkOut = dateFormat.parse(checkOutStr);
            String priceStrategyString = (String) bookingData.get("priceStrategy");
            IPriceStrategy priceStrategy = strategyService.getPriceStrategy(priceStrategyString);
            String name = (String) bookingData.get("name");
            String email = (String) bookingData.get("email");
            String phone = (String) bookingData.get("phone");
            List<String> notificationTypes = (List<String>) bookingData.get("notifications");
            List<NotificationType> notifications = notificationTypes.stream()
                    .map(NotificationType::valueOf)
                    .toList();
            Recipient recipient = new Recipient(name, email, phone, notifications);
            Booking booking = hotelManager.createBooking(roomNumber, recipient, checkIn, checkOut, priceStrategy);
            bookingData.put("totalPrice",booking.getTotalPrice());
            return bookingData;
    }
    @PostMapping("/confirmbooking")
    public void confirmBooking(@RequestBody Map<String, Object> bookingData) throws ParseException {
        String roomNumber = (String) bookingData.get("roomNumber");
        String checkInStr = (String) bookingData.get("checkIn");
        String checkOutStr = (String) bookingData.get("checkOut");
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date checkIn = dateFormat.parse(checkInStr);
        Date checkOut = dateFormat.parse(checkOutStr);
        String priceStrategyString = (String) bookingData.get("priceStrategy");
        IPriceStrategy priceStrategy = strategyService.getPriceStrategy(priceStrategyString);
        String name = (String) bookingData.get("name");
        String email = (String) bookingData.get("email");
        String phone = (String) bookingData.get("phone");
        List<String> notificationTypes = (List<String>) bookingData.get("notifications");
        List<NotificationType> notifications = notificationTypes.stream()
                .map(NotificationType::valueOf)
                .toList();
        Recipient recipient = new Recipient(name, email, phone, notifications);
        Booking booking = hotelManager.createBooking(roomNumber, recipient, checkIn, checkOut, priceStrategy);
        hotelManager.addBooking(booking);
        booking.confirm();
    }
    @GetMapping("/cancelbooking")
    public void cancelBooking(@RequestParam String id){
        Booking booking = hotelManager.findBookingById(id);
        hotelManager.removeBooking(booking);
        booking.cancel();
    }
    @GetMapping("/bookings")
    public List<BookingDTO> getAllBookings() {
        List<BookingDTO> bookingDTOList = new ArrayList<>();
        List<Booking> bookings = hotelManager.getBookings();
        for (Booking booking: bookings) {
            BookingDTO bookingDTO = new BookingDTO(booking.getId(), booking.getRoom().getRoomNumber(), booking.getRoom().getType().toString(), booking.getRecipient().getName(), booking.getCheckIn(), booking.getCheckOut(), booking.getTotalPrice());
            bookingDTOList.add(bookingDTO);
        }
        return bookingDTOList;
    }

}