package Udemy.coreja.multithreading;

public class MultithreadingExample implements Runnable{
    @Override
    public void run() {

        System.out.println("code executed by thread : "+Thread.currentThread().getName());

    }
}
