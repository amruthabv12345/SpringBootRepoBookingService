package com.room_service.roomService.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.room_service.roomService.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Long>{

	List<Room> findByAvailable(boolean b);

}
