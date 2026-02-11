package Udemy.coreja.defaultstatic;

public interface Bird {
    public void display();

    default int addSum(int a, int b){
        return a+ b;
    }
}
