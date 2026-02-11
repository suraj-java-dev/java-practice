package Udemy.coreja.stream.intermediateoperation;

import java.util.Arrays;

public class MapFlatMapExample {
    public static void main(String[] args) {
        Integer[] a = {12, 34, 23, 12, 35, 36, 36};
        Object[] array = Arrays.stream(a).distinct().toArray();
        System.out.println(Arrays.toString(array));

        //

        Integer[] array1 = Arrays.stream(a).distinct().toArray(Integer[]::new);
        System.out.println(Arrays.toString(array1));
    }
}
