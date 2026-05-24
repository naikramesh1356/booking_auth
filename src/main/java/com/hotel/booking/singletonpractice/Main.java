package com.hotel.booking.singletonpractice;

public class Main {


    static void main(String[] args) {

        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        s1.getMessage();

        System.out.println(s1);
        System.out.println(s2);
    }
}
