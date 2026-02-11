package Udemy.coreja.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Test {
    public static void main(String[] args) {
        List<Integer> sort = new ArrayList<>();
        sort.add(1);
        sort.add(4);
        sort.add(10);
        sort.add(2);
        sort.add(7);

        List<String> sort1 = new ArrayList<>();
        sort1.add("aa");
        sort1.add("bb");
        sort1.add(null);
        sort1.add("sc");
        sort1.add("dd");
        sort1.add("cc");


         sort1.stream().filter(Objects :: nonNull).forEach(System.out::println);


    }
}
