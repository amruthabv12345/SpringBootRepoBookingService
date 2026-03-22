package com.room_service.roomService.controller;

import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.room_service.roomService.entity.Room;
import com.room_service.roomService.service.RoomService;

@RestController
@RequestMapping("/rooms")
public class RoomController {

	@Autowired
	private RoomService roomService;
	
	
  /*  @GetMapping("/rooms/info")
    public String getRoomInfo() {
        return "Room 101 is available";
    }*/
    
    @PostMapping("/rooms/create")
    public Room createRoom(@RequestBody Room room){
    	return roomService.createRoom(room);
    }
    
    @GetMapping("/random")
    public Room getRandomRoom() {
        Room room = roomService.getRandomAvailableRoom();
        if (room == null) {
            throw new RuntimeException("No rooms available!");
        }
        return room;
    }
    
 

}