package com.hotel.booking.service;

import com.hotel.booking.entity.Booking;
import com.hotel.booking.repository.BookingRepository;
import com.hotel.booking.repository.RoomRepository;
import com.hotel.booking.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository,
                          RoomRepository roomRepository,
                          UserRepository userRepository) {

        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    public Booking book(Long userId,
                        Long roomId,
                        LocalDate checkIn,
                        LocalDate checkOut) {

        if (checkOut.isBefore(checkIn)) {
            throw new RuntimeException("Invalid dates");
        }

        List<Booking> existing =
                bookingRepository.findByRoomIdAndCheckOutAfterAndCheckInBefore(
                        roomId,
                        checkIn,
                        checkOut
                );

        if (!existing.isEmpty()) {
            throw new RuntimeException("Room not available");
        }

        Booking booking = new Booking();

        booking.setUser(
                userRepository.findById(userId).orElseThrow()
        );

        booking.setRoom(
                roomRepository.findById(roomId).orElseThrow()
        );

        booking.setCheckIn(checkIn);
        booking.setCheckOut(checkOut);

        return bookingRepository.save(booking);
    }
}