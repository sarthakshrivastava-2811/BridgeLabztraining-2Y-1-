import java.util.Arrays;
import java.util.Stack;

/** Stock Span: span[i] = number of consecutive days up to i with price <= price[i]. O(n). */
public class StockSpan {

    static int[] calculateSpan(int[] price) {
        int n = price.length;
        int[] span = new int[n];
        Stack<Integer> st = new Stack<>(); // indices with strictly decreasing prices

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && price[st.peek()] <= price[i]) st.pop();
            span[i] = st.isEmpty() ? i + 1 : i - st.peek();
            st.push(i);
        }
        return span;
    }

    public static void main(String[] args) {
        int[] price = {100, 80, 60, 70, 60, 75, 85};
        System.out.println(Arrays.toString(calculateSpan(price))); // [1, 1, 1, 2, 1, 4, 6]
    }
}
