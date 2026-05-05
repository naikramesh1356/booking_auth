package com.hotel.booking.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private LocalDate checkIn;
    private LocalDate checkOut;


    @ManyToOne
    private User user;

    @ManyToOne
    private Room room;

}
