package com.practice.twoloop;

public class MinMaxTwoLoop {

    /*input = {3, 7, 2, 9, 5}

    o/p = min 2  max =9*/
    public static void main(String[] args) {
        int[] arr = {3, 7, 2, 9, 5};

        for(int i = 0; i < arr.length; i++){
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] > arr[j]){
                    int temp = arr[j];
                    arr[j] = arr[i];
                    arr[i] = temp;
                }
            }
        }
        System.out.println("min value = " + arr[0]);

        System.out.println("Max Value = " + arr[4]);

    }
}
