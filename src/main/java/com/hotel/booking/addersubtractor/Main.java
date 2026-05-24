package com.hotel.booking.addersubtractor;


import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Main {

    static void main(String[] args) throws ExecutionException, InterruptedException {


        Value value = new Value();

        Lock lock  = new ReentrantLock(true);

        Adder adder = new Adder(value, lock);
        Subtractor subtractor = new Subtractor(value, lock);

        ExecutorService es = Executors.newCachedThreadPool();

        Future<Void> addFuture = es.submit(adder);
        Future<Void> subtractorFuture = es.submit(subtractor);

        addFuture.get();
        subtractorFuture.get();


        es.shutdown();

        System.out.println("value.value "+value.value);

    }
}
