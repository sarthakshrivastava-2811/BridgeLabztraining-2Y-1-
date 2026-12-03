import java.util.HashSet;
import java.util.Set;

/** Longest run of consecutive integers in an unsorted array. O(n). */
public class LongestConsecutiveSequence {

    static int longest(int[] a) {
        Set<Integer> set = new HashSet<>();
        for (int x : a) set.add(x);
        int best = 0;

        for (int x : set) {
            if (!set.contains(x - 1)) {          // x is the start of a sequence
                int cur = x, len = 1;
                while (set.contains(cur + 1)) { cur++; len++; }
                best = Math.max(best, len);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longest(new int[]{100, 4, 200, 1, 3, 2})); // 4 (1,2,3,4)
        System.out.println(longest(new int[]{9, 1, 4, 7, 3, 2, 8, 5, 6})); // 9
    }
}
