package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Leetcode1700 {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> studentQueue = new LinkedList<>();
        Stack<Integer> sandwichStack = new Stack<>();

        for (int student : students) {
            studentQueue.offer(student);
        }

        for (int i = sandwiches.length - 1; i >= 0; i--) {
            sandwichStack.push(sandwiches[i]);
        }

        int rotations = 0;
        while (!studentQueue.isEmpty() && rotations < studentQueue.size()) {
            if (studentQueue.peek() == sandwichStack.peek()) {
                studentQueue.poll();
                sandwichStack.pop();
                rotations = 0;
            } else {
                studentQueue.offer(studentQueue.poll());
                rotations++;
            }
        }

        return studentQueue.size();
    }

    public static void main(String[] args) {
        Leetcode1700 solution = new Leetcode1700();

        int[] students = {1, 1, 0, 0};
        int[] sandwiches = {0, 1, 0, 1};
        System.out.println(solution.countStudents(students, sandwiches)); // 0
    }
}
