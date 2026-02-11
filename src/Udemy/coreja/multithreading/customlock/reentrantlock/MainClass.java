package Udemy.coreja.multithreading.customlock.reentrantlock;

import java.util.concurrent.locks.ReentrantLock;

public class MainClass {
    public static void main(String[] args) {
        ReentrantLock lock = new ReentrantLock();
        SharedResourceClass resource1 = new SharedResourceClass();
        Thread th1 = new Thread(() -> {
            resource1.producer(lock);
        });
        SharedResourceClass resource2 = new SharedResourceClass();
        Thread th2 = new Thread(() -> resource2.producer(lock));

        th1.start();
        th2.start();
    }
}
