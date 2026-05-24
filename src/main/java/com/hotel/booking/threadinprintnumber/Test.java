package com.hotel.booking.threadinprintnumber;



public class Test {

    public static void main(String[] args) {

        for(int i=0; i<=10; i++){

            PrintNumber printNumber = new PrintNumber(i);

            Thread t1 = new Thread(printNumber);

            t1.start();


        }


    }
}
