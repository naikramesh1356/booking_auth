package com.hotel.booking.practice_s;

public class Singleton {

    private static Singleton instance;

    private Singleton(){
        System.out.println("Created object ");
    }

    public static Singleton getInstance(){
        if (instance == null){
            instance = new Singleton();
        }
        return instance;
    }

    public void getMessage(){
        System.out.println("Hello from singleton class");
    }
}
