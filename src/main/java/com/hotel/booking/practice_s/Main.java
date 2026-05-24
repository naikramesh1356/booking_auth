package com.hotel.booking.practice_s;

public class Main {

    static void main(String[] args) {

        Singleton s1 = Singleton.getInstance();

        s1.getMessage();
        System.out.println(s1);
    }
}
