package com.hotel.booking.threadinprintnumber;

public class PrintNumber implements Runnable{

    int no;

    public PrintNumber(int no) {
        this.no = no;
    }

    @Override
    public void run() {
        System.out.println(no+" , printed By Thread  " +Thread.currentThread().getName());

    }
}
