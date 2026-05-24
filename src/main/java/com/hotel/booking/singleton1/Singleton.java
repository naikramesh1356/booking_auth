package com.hotel.booking.singleton1;

public class Singleton implements Runnable {

    private static Singleton ins = null;

    private Singleton() {

    }

    public static Singleton getInstance() {

        if (ins == null) {
            ins = new Singleton();
        }

        return ins;
    }

    @Override
    public void run() {
        System.out.println("Thread running...");
    }
}
