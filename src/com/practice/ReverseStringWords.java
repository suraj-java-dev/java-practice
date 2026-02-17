package com.practice;

public class ReverseStringWords {
    public static void main(String[] args) {
        String str = "Hello, world! How are you?";

        String[] input = str.split(" ");

     //   System.out.println(input.toString());

        String result = "";

        for(int i = input.length-1; i >= 0; i--){
            result = result + input[i];
            if(i != 0){
                result = result + " ";
            }
        }
        System.out.println(result);
    }
}
