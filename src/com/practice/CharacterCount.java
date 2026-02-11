package com.practice;

import java.util.HashMap;

public class CharacterCount {
    public static void main(String[] args) {
        String s = "suraj surjagade";
      //  int s1 = s.length();

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }





        System.out.println(map);
    }
}
