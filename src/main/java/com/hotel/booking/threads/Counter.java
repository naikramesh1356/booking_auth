package com.hotel.booking.threads;



// Synchronized Example
class Counter {

    int count = 0;

    public synchronized void increment() {
        count++;
    }
}

