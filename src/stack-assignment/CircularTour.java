import java.util.Stack;

/**
 * Circular Tour using a Stack.
 * The stack holds the candidate starting pumps. Whenever the running surplus drops below zero,
 * the current candidate (and every pump before the failure point) cannot be a start, so the next
 * pump is pushed as the new candidate. If total petrol >= total distance, the top of the stack is the answer.
 */
public class CircularTour {

    static int tour(int[] petrol, int[] distance) {
        int n = petrol.length;
        Stack<Integer> candidates = new Stack<>();
        candidates.push(0);
        int surplus = 0, total = 0;

        for (int i = 0; i < n; i++) {
            int diff = petrol[i] - distance[i];
            surplus += diff;
            total += diff;
            if (surplus < 0) {                    // cannot reach pump i+1 from the current candidate
                surplus = 0;
                candidates.push(i + 1);           // try the next pump as the start
            }
        }
        return total >= 0 ? candidates.peek() : -1;
    }

    public static void main(String[] args) {
        int[] petrol   = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};
        System.out.println("Start at pump: " + tour(petrol, distance)); // 1
        System.out.println("Start at pump: " + tour(new int[]{1, 2}, new int[]{5, 5})); // -1
        System.out.println("Start at pump: " + tour(new int[]{1, 2, 6}, new int[]{2, 3, 2})); // 2
    }
}
