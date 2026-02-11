package Udemy.coreja.collecton.hierarachy.hashmaps;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapExample {
    public static void main(String[] args) {
        Map<Integer, String> rollnumberVsName = new HashMap<>();
        rollnumberVsName.put(null, "test");
        rollnumberVsName.put(0, null);
        rollnumberVsName.put(1, "a");
        rollnumberVsName.put(2, "b");

        //compute if present

        rollnumberVsName.putIfAbsent(null, "Test");
        rollnumberVsName.putIfAbsent(0, "Zero");
        rollnumberVsName.putIfAbsent(3, "c");
        rollnumberVsName.putIfAbsent(4, "d");


     for(Map.Entry<Integer, String> entryMap : rollnumberVsName.entrySet()){
         Integer key = entryMap.getKey();
         String value = entryMap.getValue();
         System.out.println("key: " + key + "  value: " + value);
     }

     //isEmpty





    }
}
