import java.util.Arrays;
import java.util.Stack;

/**
 * Sliding Window Maximum using only Stack methods (push / pop / peek / isEmpty).
 * The window is a queue built from two stacks; every stack entry stores {value, max so far in that stack},
 * so the window maximum is available in O(1). Overall O(n).
 */
public class SlidingWindowMaximum {

    static class MaxQueue {
        private final Stack<int[]> in = new Stack<>();    // entries: {value, maxInThisStack}
        private final Stack<int[]> out = new Stack<>();

        void enqueue(int x) {
            int max = in.isEmpty() ? x : Math.max(x, in.peek()[1]);
            in.push(new int[]{x, max});
        }

        void dequeue() {
            if (out.isEmpty())                              // move everything, rebuilding running maximums
                while (!in.isEmpty()) {
                    int x = in.pop()[0];
                    int max = out.isEmpty() ? x : Math.max(x, out.peek()[1]);
                    out.push(new int[]{x, max});
                }
            out.pop();                                      // oldest element leaves the window
        }

        int max() {
            if (in.isEmpty()) return out.peek()[1];
            if (out.isEmpty()) return in.peek()[1];
            return Math.max(in.peek()[1], out.peek()[1]);
        }
    }

    static int[] maxSlidingWindow(int[] a, int k) {
        int n = a.length;
        if (n == 0 || k <= 0) return new int[0];
        int[] res = new int[n - k + 1];
        MaxQueue window = new MaxQueue();

        for (int i = 0; i < n; i++) {
            window.enqueue(a[i]);
            if (i >= k) window.dequeue();                   // element a[i-k] slides out
            if (i >= k - 1) res[i - k + 1] = window.max();
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println(Arrays.toString(maxSlidingWindow(a, 3))); // [3, 3, 5, 5, 6, 7]
    }
}
