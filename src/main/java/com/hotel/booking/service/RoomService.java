package com.hotel.booking.service;


import com.hotel.booking.entity.Room;
import com.hotel.booking.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService {

    private final RoomRepository repo;

    public RoomService(RoomRepository repo){
        this.repo = repo;
    }

    public Room addRoom(Room room){
        return repo.save(room);
    }
    public List<Room> getAll(){
        return repo.findAll();
    }
}
