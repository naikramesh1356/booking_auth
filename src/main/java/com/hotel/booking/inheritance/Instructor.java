package com.hotel.booking.inheritance;

public class Instructor extends User{

    String batchName;
    Double avgRate;

    public void scheduleClass(){
        System.out.println("scheduling a class ");
    }
}
