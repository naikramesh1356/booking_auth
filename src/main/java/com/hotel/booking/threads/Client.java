package com.hotel.booking.threads;

public class Client {

    static void main(String[] args) throws Exception {

        MyThread1 t1  = new MyThread1();

        t1.start();
        t1.join();

        System.out.println("Main Finished!");

    }
}
