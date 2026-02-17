package com.practice;

public class Test22 {
    public static void main(String[] args) {
        String str = "welcome to pune ";

        String[] input = str.split(" ");

        String result = "";

        for (int i = input.length - 1; i >= 0; i--) {

            result = result + input[i];

            if(i != 0){
                result = result + " ";
            }
        }
        System.out.println(result);
    }

}
