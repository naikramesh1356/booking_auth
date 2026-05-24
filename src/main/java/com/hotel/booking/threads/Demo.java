package com.hotel.booking.threads;

public class Demo {
    static void main(String[] args) {

        MyThread t1 = new MyThread();
        t1.start();

        for (int i=1; i<=5; i++){
            System.out.println("Main Thread : "+ i);
        }
    }
}
