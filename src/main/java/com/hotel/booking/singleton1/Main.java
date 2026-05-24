package com.hotel.booking.singleton1;

public class Main {

    public static void main(String[] args) {

        Singleton s1 = Singleton.getInstance();

        Thread t = new Thread(s1);
        System.out.println("completed!");
        t.start();


    }
}
