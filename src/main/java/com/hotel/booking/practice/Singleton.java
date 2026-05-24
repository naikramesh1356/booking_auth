package com.hotel.booking.practice;

public class Singleton {

    private static Singleton ins=null;

    private Singleton(){
    }

    public static Singleton getIns() {
        if (ins == null){
            ins = new Singleton();
        }
        return ins;
    }
}
