package Udemy.coreja.defaultstatic;

public class Main {
    public static void main(String[] args) {
        Bird b1 = new Eagle();
        Bird b2 = new Hen();
        
        b1.display();
        b2.display();
        int i1 = b2.addSum(2, 5);
        System.out.println(i1);
    }
}
