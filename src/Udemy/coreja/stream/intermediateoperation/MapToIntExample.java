package Udemy.coreja.stream.intermediateoperation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

//  Without mapToInt, sum() is not available

//    Common Use Cases

// 1   Calculate sum / average / max / min

// 2   Convert Stream<Integer> → IntStream

// 3   Work with numeric data efficiently


//mapToInt converts an object stream into an IntStream to perform
// efficient numeric operations without boxing overhead.



public class MapToIntExample {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(21, 13, 34, 45, 76, 23, 25, 13);
       int sum = list.stream().mapToInt(Integer::intValue).sum();
       System.out.println(sum);


       List<String> list2 = Arrays.asList("21", "23", "56", "64", "87");
        IntStream number = list2.stream().mapToInt((String value) -> Integer.parseInt(value));
        int[] a = number.toArray();
        System.out.println(a);

    }
}
