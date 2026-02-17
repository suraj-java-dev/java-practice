package com.practice;

import java.util.Arrays;

public class AnagramProgram {
    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";

        char[] char1 = s1.toCharArray();
        char[] char2 = s2.toCharArray();

        Arrays.sort(char1);
        Arrays.sort(char2);

        boolean result = Arrays.equals(char1, char2);

        if (result) {
            System.out.println("anagram");
        } else {
            System.out.println("not anagram");
        }

    }
}
