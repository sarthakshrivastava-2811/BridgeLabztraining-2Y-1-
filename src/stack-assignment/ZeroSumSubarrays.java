import java.util.*;

/** Find all subarrays with sum 0 using a map: prefixSum -> list of indices. */
public class ZeroSumSubarrays {

    static List<int[]> zeroSumSubarrays(int[] a) {
        List<int[]> res = new ArrayList<>();
        Map<Integer, List<Integer>> map = new HashMap<>();
        map.computeIfAbsent(0, k -> new ArrayList<>()).add(-1); // empty prefix
        int sum = 0;

        for (int i = 0; i < a.length; i++) {
            sum += a[i];
            if (map.containsKey(sum))                      // sum repeated -> zero-sum subarrays
                for (int start : map.get(sum)) res.add(new int[]{start + 1, i});
            map.computeIfAbsent(sum, k -> new ArrayList<>()).add(i);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        for (int[] r : zeroSumSubarrays(a))
            System.out.println("[" + r[0] + ", " + r[1] + "] -> "
                    + Arrays.toString(Arrays.copyOfRange(a, r[0], r[1] + 1)));
    }
}
