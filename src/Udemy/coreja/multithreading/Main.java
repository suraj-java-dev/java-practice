package Udemy.coreja.multithreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

public class Main {
    public static void main(String[] args) {
        System.out.println("Going inside main method : "+Thread.currentThread().getName());
        MultithreadingExample runnableObj = new MultithreadingExample();
        Thread thread = new Thread(runnableObj);
        thread.start();
        System.out.println("finish main method : "+Thread.currentThread().getName());

    }
}

