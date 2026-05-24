package com.hotel.booking.singletonpractice;

import jdk.swing.interop.SwingInterOpUtils;
import org.hibernate.bytecode.enhance.spi.interceptor.SessionAssociableInterceptor;

public class Singleton {


    private static Singleton ist;

    private Singleton(){
        System.out.println("Singleton object created");
    }

    public static Singleton getInstance(){
        if (ist == null){
            ist = new Singleton();
        }
        return ist;
    }

    public void getMessage(){
        System.out.println("Hello from singleton class");
    }
}

