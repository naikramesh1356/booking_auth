package com.hotel.booking.threadingpractice;

public class HelloWorld implements Runnable{
    @Override
    public void run() {
        System.out.println("Hello world "+ Thread.currentThread().getName());
    }
}
