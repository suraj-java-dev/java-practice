package com.practice.inprogram;

import java.util.concurrent.ThreadPoolExecutor;

public class HighestElement {
    public static void main(String[] args) {


        int[] arr = {1, 4, 67, 44, 34, 2, 5};
        int n = 5;   // n=5 5th highest, n=4 4th highest

        // mannual descending order (no predefined logic-)

        for (int i =0; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                }
            }
        }

        int count = 1;
        int result = arr[0];
        for (int i =1; i < arr.length; i++) {
            if(arr[i] != arr[i - 1]){
                count++;
                result = arr[i];
            }
            if(count == n){
                break;
            }
        }
        System.out.println(n + " highest element = " + result);
    }
}







