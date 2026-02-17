package com.practice;

import java.util.Optional;

public class NullPointerDemo {
    public static void main(String[] args) {

        String str = null;

        if (str != null) {

            int length = str.length();
            System.out.println(length);
        }
        System.out.println("length not found");
    }
}

