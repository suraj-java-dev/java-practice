package com.practice.twoloop;

public class PairsWithEvenSum {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6};

        for(int i = 0; i< arr.length; i++){
            for(int j =i+1; j< arr.length; j++){
              int   sum  =arr[i] + arr[j];
                if(sum % 2 == 0){
                    System.out.println("(" +arr[i] + " ," + arr[j] + ")");
                }
            }
        }
// if((arr[i] + arr[j]) % 2 == 0){ ye laga diya to bhi best he jaise ki sm ki jarurat vagere nhi he ---right
    }
}
