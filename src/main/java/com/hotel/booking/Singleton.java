package com.hotel.booking;

public class Singleton {
    private static Singleton ins;

    private Singleton(){
    }

    public static Singleton getIns(){
        if(ins == null){
            ins = new Singleton();
        }
        return ins;
    }
}
