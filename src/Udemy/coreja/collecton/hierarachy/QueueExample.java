package Udemy.coreja.collecton.hierarachy;

import java.util.ArrayDeque;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {
        Queue<Integer> pq =new PriorityQueue<>();
        pq.add(21);
        pq.add(12);
        pq.add(14);
        pq.add(33);
        pq.add(15);
        pq.add(9);

        System.out.println(pq);


    }
}
