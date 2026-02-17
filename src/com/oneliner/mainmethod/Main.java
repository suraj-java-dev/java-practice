package com.oneliner.mainmethod;

public class Main {
    public static void main(String[] args) {
        Parent p1 = new Parent();
        p1.show();   // parent version

        Parent p2 = new Child();
        p2.show();     // parent version----(Not child)   if static is remove then child version

        Child p3 = new Child();
        p3.show();          // Child version
    }


    /*Static methods belong to class, not object, so they don’t participate in runtime polymorphism.
    When a child defines the same static method, it hides the parent method.
    JVM decides which static method to call based on the reference type at compile time.*/
}


//Quick Recap---(interview ready)

/*
✅ Static method

Class level pe hota hai

Compile time binding

Reference type decide karta hai

null reference se bhi call ho sakta hai

❌ Non-static method

Object level pe hota hai

Runtime polymorphism

Object type decide karta hai

null hua ⇒ NullPointerException*/
