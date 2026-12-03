import java.util.Stack;

/** Sort a stack using recursion only (no loops, no extra data structure). */
public class SortStackRecursion {

    static void sort(Stack<Integer> s) {
        if (s.isEmpty()) return;
        int top = s.pop();
        sort(s);                 // sort the remaining stack
        insertSorted(s, top);    // put popped element at correct position
    }

    // Insert x so the stack stays sorted (largest on top)
    static void insertSorted(Stack<Integer> s, int x) {
        if (s.isEmpty() || s.peek() <= x) { s.push(x); return; }
        int t = s.pop();
        insertSorted(s, x);
        s.push(t);
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(30); s.push(-5); s.push(18); s.push(14); s.push(-3);
        System.out.println("Before: " + s);
        sort(s);
        System.out.println("After (bottom -> top, ascending): " + s);
    }
}
