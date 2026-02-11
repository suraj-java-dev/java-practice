package com.practice;

import java.util.HashMap;

public class Demo {
    public static void main(String[] args) {
        HashMap<Integer, String> hm = new HashMap<>();
        hm.put(1, "a");
        hm.put(2, "b");
        hm.put(3, "b");
        hm.put(4, "a");
        hm.put(1, "e");

System.out.println(hm);
    }
}
