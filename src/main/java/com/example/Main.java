package com.example;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void print(AtomicInteger i) {
        System.out.println(i.get());
        i.addAndGet(1);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {

        Lock lock = new ReentrantLock();
        final int count = 10;
        AtomicInteger i = new AtomicInteger(0);

        Thread thread1 = new Thread(() -> {
            while (i.get() < count) {
                lock.lock();
                try {
                    if (i.get() % 2 == 0) {
                        print(i);
                    }
                } finally {
                    lock.unlock();
                }
            }
        });
        Thread thread2 = new Thread(() -> {
            while (i.get() < count) {
                lock.lock();
                try {
                    if (i.get() % 2 != 0) {
                        print(i);
                    }
                } finally {
                    lock.unlock();
                }
            }
        });

        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}