package com.practice.twoloop;

/*program
        input = {5, 2, 9, 1, 7}
output = {9, 7, 5, 2, 1}*/


public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 7};

        for(int i =0; i< arr.length;i++){
            for(int j=i+1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                }
            }
        }
        for(int sum : arr){
            System.out.println(sum);
        }
    }
}
