package com.hotel.booking.threadinprintnumber;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Threadpool {

    static void main(String[] args) {

        ExecutorService executorService = Executors.newFixedThreadPool(10);

        for(int i=0; i<=100; i++){

            if(i ==80){
                System.out.println("Something");
            }
            PrintNumber printNumber = new PrintNumber(i);
            executorService.execute(printNumber);
        }
        executorService.shutdown();
    }
}
