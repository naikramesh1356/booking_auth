package com.hotel.booking.controller;


import com.hotel.booking.entity.Booking;
import com.hotel.booking.service.BookingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.swing.plaf.PanelUI;
import java.time.LocalDate;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service){
        this.service = service;
    }
    @PostMapping
    public Booking book(@RequestParam Long userId,
                        @RequestParam Long roomId,
                        @RequestParam String checkIn,
                        @RequestParam String checkOut){
        return service.book(
                userId,
                roomId,
                LocalDate.parse(checkIn),
                LocalDate.parse(checkOut)
        );
    }
}
