import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/** Two Sum: return indices of two numbers adding up to target. O(n). */
public class TwoSum {

    static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> idx = new HashMap<>(); // value -> index
        for (int i = 0; i < a.length; i++) {
            Integer j = idx.get(target - a[i]);
            if (j != null) return new int[]{j, i};
            idx.put(a[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9))); // [0, 1]
        System.out.println(Arrays.toString(twoSum(new int[]{3, 2, 4}, 6)));      // [1, 2]
    }
}
