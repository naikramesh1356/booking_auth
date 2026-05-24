package com.hotel.booking.threads;

public class MyThread1 extends Thread{

    public void run (){
        try {
            for (int i=1; i<=5; i++){
                System.out.println(i);
                Thread.sleep(1000);
            }
        } catch (Exception e){
            System.out.println(e);
        }
    }
}






//
//
//import java.util.concurrent.locks.Lock;
//import java.util.concurrent.locks.ReentrantLock;
//
//class Counter {
//
//    int count = 0;
//
//    Lock lock = new ReentrantLock();
//
//    public void increment() {
//
//        lock.lock();
//
//        try {
//
//            count++;
//
//        } finally {
//
//            lock.unlock();
//        }
//    }
//}
//
//public class Main {
//
//    public static void main(String[] args)
//            throws Exception {
//
//        Counter counter = new Counter();
//
//        Thread t1 = new Thread(() -> {
//
//            for (int i = 0; i < 10000; i++) {
//                counter.increment();
//            }
//
//        });
//
//        Thread t2 = new Thread(() -> {
//
//            for (int i = 0; i < 10000; i++) {
//                counter.increment();
//            }
//
//        });
//
//        t1.start();
//        t2.start();
//
//        t1.join();
//        t2.join();
//
//        System.out.println(counter.count);
//    }
//}