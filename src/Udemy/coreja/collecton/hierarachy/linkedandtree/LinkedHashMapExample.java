package Udemy.coreja.collecton.hierarachy.linkedandtree;

import com.sun.jdi.Value;

import java.util.LinkedHashMap;
import java.util.Map;
// same hashmap but LinkedHashMap  ----insertion order preserved
// 2nd differnce is similar to hashmap, but also
// uses double linked list
public class LinkedHashMapExample {
    public static void main(String[] args) {
        Map<Integer, String> lm = new LinkedHashMap<>();
        lm.put(1, "ss");
        lm.put(2, "sa");
        lm.put(4, "ssb");
        lm.put(3, "s");
        System.out.println(lm);

    }
}
