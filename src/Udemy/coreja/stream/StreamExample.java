package Udemy.coreja.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// without stream 1st and then using stream
public class StreamExample {
    public static void main(String[] args) {
        List<Integer> salary = new ArrayList<>();
        salary.add(3000);
        salary.add(3500);
        salary.add(50000);
        salary.add(2500);
        salary.add(1000);


        int count = 0;
        for(Integer salaryCount : salary){
            if(salaryCount >= 3000){
               count ++;
            }
        }
        System.out.println(count);
// with stream

        long count1 = salary.stream().filter(n -> n > 3000).count();

        System.out.println(count1);

    }
}
