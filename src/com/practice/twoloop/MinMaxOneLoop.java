package com.practice.twoloop;

public class MinMaxOneLoop {
    public static void main(String[] args) {
        int[] arr = {3, 2, 5, 7, 9, 6};

        int min = arr[0];
        int max = arr[0];

        for(int i = 1; i< arr.length; i++) {

            if (min > arr[i]) {
                min = arr[i];
            } 
            if(max < arr[i]){
                max = arr[i];
            }
        }
            System.out.println("minimum value "+ min + " max value  " + max);
        }


    }


