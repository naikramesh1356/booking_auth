package com.hotel.booking.practice;

public class Client1 {

    public static void main(String[] args) {

//        Singleton s1 = Singleton.getIns();
//        Singleton s2 = Singleton.getIns();

        SingletonThread s1 = SingletonThread.getInstance();
        SingletonThread s2 = SingletonThread.getInstance();



        System.out.println(s1 == s2);
    }
}
