package com.example.HotelBookingSystem.Controllers;

import com.example.HotelBookingSystem.Models.IRoom;
import com.example.HotelBookingSystem.Models.RoomType;
import com.example.HotelBookingSystem.Services.HotelManager;
import com.example.HotelBookingSystem.Services.RoomFactory;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {
    private HotelManager hotelManager;
    private RoomFactory roomFactory;
    public AdminController(HotelManager hotelManager, RoomFactory roomFactory){
        this.hotelManager = hotelManager;
        this.roomFactory = roomFactory;
    }
    @PostMapping("/addroom")
    public void addRoom(@RequestParam String roomNumber, @RequestParam String roomType) {
        try {
            IRoom room = roomFactory.createRoom(RoomType.valueOf(roomType), roomNumber);
            hotelManager.addRoom(room);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();

        List<IRoom> allRooms = hotelManager.getRooms();
        int availableRooms = hotelManager.findAvailableRooms().size();

        stats.put("totalRooms", allRooms.size());
        stats.put("availableRooms", availableRooms);
        stats.put("occupiedRooms", allRooms.size() - availableRooms);

        Map<RoomType, Integer> typeStats = new HashMap<>();
        for (IRoom room : allRooms) {
            typeStats.put(room.getType(), typeStats.getOrDefault(room.getType(), 0) + 1);
        }
        stats.put("typeStats", typeStats);

        return stats;
    }
}
