package com.example.HotelBookingSystem.Controllers;

import com.example.HotelBookingSystem.Models.IRoom;
import com.example.HotelBookingSystem.Models.RoomType;
import com.example.HotelBookingSystem.Services.HotelManager;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotel")
public class HotelController {
    private HotelManager hotelManager;
    public HotelController(HotelManager hotelManager){
        this.hotelManager = hotelManager;
    }
    @GetMapping("/rooms")
    public List<IRoom> getAllRooms() {
        return hotelManager.getRooms();
    }
    @GetMapping("/rooms/number/{number}")
    public IRoom getRoomByNumber(@RequestParam String number) {
        return hotelManager.findRoomByNumber(number);
    }
    @GetMapping("/rooms/available")
    public List<IRoom> getAvailableRooms() {
        return hotelManager.findAvailableRooms();
    }
    @GetMapping("/rooms/type")
    public List<IRoom> getRoomsByType(@RequestParam String type) {
        RoomType roomType = RoomType.valueOf(type);
        return hotelManager.findAvailableRooms(roomType);
    }
    @GetMapping("/rooms/price")
    public List<IRoom> getRoomsByPrice(@RequestParam double minPrice, @RequestParam double maxPrice) {
        return hotelManager.findAvailableRooms(minPrice, maxPrice);
    }
    @GetMapping("/rooms/capacity")
    public List<IRoom> getRoomsByCapacity(@RequestParam int minCapacity) {
        return hotelManager.findAvailableRooms(minCapacity);
    }
    @GetMapping("/rooms/search")
    public List<IRoom> getRoomsBySearch(@RequestParam(required = false) String ifAvailable, @RequestParam(required = false) String type, @RequestParam(required = false) Double minPrice, @RequestParam(required = false) Double maxPrice, @RequestParam(required = false) Integer minCapacity) {
        RoomType roomType = null;
        if(type!=null){
            roomType = RoomType.valueOf(type);
        }
        boolean ifRoomAvailable = Boolean.parseBoolean(ifAvailable);
        return hotelManager.findRooms(ifRoomAvailable, roomType, minPrice, maxPrice, minCapacity);
    }

}