import java.util.HashSet;
import java.util.Set;

/** Check whether any pair sums to target. O(n) time, O(n) space. */
public class PairWithGivenSum {

    static boolean hasPair(int[] a, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int x : a) {
            if (seen.contains(target - x)) return true;
            seen.add(x);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] a = {8, 4, 1, 6, 10};
        System.out.println(hasPair(a, 14)); // true (4 + 10)
        System.out.println(hasPair(a, 100)); // false
    }
}
