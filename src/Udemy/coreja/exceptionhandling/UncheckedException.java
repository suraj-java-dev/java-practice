package Udemy.coreja.exceptionhandling;



public class UncheckedException {
    public static void main(String[] args) {
        method1();
    }
        public static void method1(){
            throw new ArithmeticException();
        }
    }

