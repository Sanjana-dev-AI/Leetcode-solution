import java.util.*;

class Solution {
    public long maxProduct(String s) {
        int n = s.length();

        // d[i] = radius of longest odd palindrome centered at i
        int[] d = new int[n];

        int l = 0;
        int r = -1;

        for (int i = 0; i < n; i++) {

            int k;

            if (i > r) {
                k = 1;
            } else {
                k = Math.min(d[l + r - i], r - i + 1);
            }

            while (i - k >= 0 &&
                   i + k < n &&
                   s.charAt(i - k) == s.charAt(i + k)) {
                k++;
            }

            d[i] = k;

            if (i + k - 1 > r) {
                l = i - k + 1;
                r = i + k - 1;
            }
        }

        // Maximum palindrome ending at or before i
        int[] left = new int[n];

        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            dq.addLast(i);

            while (!dq.isEmpty() &&
                   dq.peekFirst() + d[dq.peekFirst()] - 1 < i) {
                dq.pollFirst();
            }

            int center = dq.peekFirst();

            left[i] = 2 * (i - center) + 1;
        }

        for (int i = 1; i < n; i++) {
            left[i] = Math.max(left[i], left[i - 1]);
        }

        // Maximum palindrome starting at or after i
        int[] right = new int[n];

        dq.clear();

        for (int i = n - 1; i >= 0; i--) {

            dq.addLast(i);

            while (!dq.isEmpty() &&
                   dq.peekFirst() - d[dq.peekFirst()] + 1 > i) {
                dq.pollFirst();
            }

            int center = dq.peekFirst();

            right[i] = 2 * (center - i) + 1;
        }

        for (int i = n - 2; i >= 0; i--) {
            right[i] = Math.max(right[i], right[i + 1]);
        }

        long ans = 0;

        // Split between i and i+1
        for (int i = 0; i < n - 1; i++) {
            long product = (long) left[i] * right[i + 1];
            ans = Math.max(ans, product);
        }

        return ans;
    }
}