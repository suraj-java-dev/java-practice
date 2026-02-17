package com.practice;

import java.util.HashMap;

public class CharCount {
    public static void main(String[] args) {
        String str = "interview";

        HashMap<Character, Integer> count = new HashMap<>();

        for(int i = 0; i<str.length(); i++){

            char ch = str.charAt(i);

            count.put(ch, count.getOrDefault(ch, 0) + 1);
        }
        System.out.println(count);


    }
}
