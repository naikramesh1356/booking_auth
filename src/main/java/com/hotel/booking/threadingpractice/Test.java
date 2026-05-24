package com.hotel.booking.threadingpractice;

public class Test {

    static void main(String[] args) {

        HelloWorld helloWorld = new HelloWorld();

        Thread t1 = new Thread(helloWorld);

        t1.start();

        dosomething();

    }

    private static void dosomething() {
        System.out.println("Hello Test "+Thread.currentThread().getName());
    }
}
