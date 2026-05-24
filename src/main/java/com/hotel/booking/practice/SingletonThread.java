package com.hotel.booking.practice;

public class SingletonThread {

    private static SingletonThread abc = null;

    private SingletonThread(){

    }
    public static synchronized SingletonThread getInstance(){

        if (abc ==  null){
            abc = new SingletonThread();

        }
        return abc;

    }
}
