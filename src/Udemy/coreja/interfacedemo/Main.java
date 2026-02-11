package Udemy.coreja.interfacedemo;

public class Main {
    public static void main(String[] args) {
        Bird b1 = new Hen();
        Bird b2 = new Eagle();
        b2.fly();
        b1.fly();
    }
}
