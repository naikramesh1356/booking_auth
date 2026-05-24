package com.hotel.booking.threadingpractice;

public class Number {

    public static void main() {

        for(int i=1; i<=10; i++){
            PrintNumber printNumber = new PrintNumber(i);

            Thread t1 = new Thread(printNumber);

            t1.start();
        }

    }
}
