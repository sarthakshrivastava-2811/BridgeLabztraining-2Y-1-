package Queue;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

public class DemoQueue {
    public static void main(String[] args) {
        Queue<Integer> q1 = new ArrayBlockingQueue<>(4);

        try {
            q1. add(10);
            q1.add(20);
            q1.add(30);
            q1.add(40);
            q1.add(50);
        } catch (IllegalStateException exception) {
            System.out.println("Queue is full. Cannot add more elements.");
        }

        System.out.println(q1);
    }
}
