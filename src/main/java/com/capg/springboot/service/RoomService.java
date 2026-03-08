package com.capg.springboot.service;

import java.util.List;
import com.capg.entity.Room;

public interface RoomService {

	Room createRoom(Room room);

	List<Room> getAllRooms();

	Room getRoomById(int id);

	Room updateRoom(int id, Room room);

	void deleteRoom(int id);
}