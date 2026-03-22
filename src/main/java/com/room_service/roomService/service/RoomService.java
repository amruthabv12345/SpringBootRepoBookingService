package com.room_service.roomService.service;

import com.room_service.roomService.entity.Room;
import com.room_service.roomService.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class RoomService {

    private final RoomRepository roomRepository;
    private final Random random = new Random();
    
    public Room createRoom(Room room) {
        return roomRepository.save(room);
    }
    
    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    // Get all available rooms
    public List<Room> getAvailableRooms() {
        return roomRepository.findByAvailable(true);
    }

    // Get one random available room
    public Room getRandomAvailableRoom() {
        List<Room> availableRooms = roomRepository.findByAvailable(true);

        if (availableRooms.isEmpty()) {
            return null;  // No rooms available
        }

        int index = random.nextInt(availableRooms.size());
        return availableRooms.get(index);
    }

    // Book a specific room (mark as unavailable)
    public Room bookRoom(Long roomId) {
        Optional<Room> roomOpt = roomRepository.findById(roomId);

        if (roomOpt.isPresent()) {
            Room room = roomOpt.get();
            room.setAvailable(false);
            return roomRepository.save(room);
        }
        return null;
    }
    // Add new room
    public Room addRoom(Room room) {
        return roomRepository.save(room);
    }
    
    
}
