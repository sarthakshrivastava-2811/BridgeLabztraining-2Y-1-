import java.util.LinkedList;
import java.util.Queue;

/**
 * Circular Tour: find the starting pump index from which a full circle is possible, else -1.
 * Queue simulates the current tour; when surplus goes negative, drop pumps from the front.
 */
public class CircularTour {

    static int tour(int[] petrol, int[] distance) {
        int n = petrol.length;
        Queue<Integer> q = new LinkedList<>();
        int surplus = 0;

        for (int i = 0; i < 2 * n && q.size() < n; i++) {
            int idx = i % n;
            q.add(idx);
            surplus += petrol[idx] - distance[idx];
            while (surplus < 0 && !q.isEmpty()) {
                int r = q.poll();
                surplus -= petrol[r] - distance[r];
            }
        }
        return q.size() == n ? q.peek() : -1;
    }

    public static void main(String[] args) {
        int[] petrol   = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};
        System.out.println("Start at pump: " + tour(petrol, distance)); // 1
        System.out.println("Start at pump: " + tour(new int[]{1, 2}, new int[]{5, 5})); // -1
    }
}
