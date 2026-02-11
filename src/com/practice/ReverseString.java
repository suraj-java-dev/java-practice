package com.practice;

import com.sun.tools.javac.Main;

import java.util.Comparator;
import java.util.HashMap;

public class ReverseString {
    public static void main(String[] args) {

        String s = "suraj";
        String rev = "";

        for(int i = s.length()-1; i >= 0; i--){
            rev = rev + s.charAt(i);
        }
        System.out.println(rev);

    }


}





