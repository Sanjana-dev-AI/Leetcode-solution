import java.util.*;

class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {

        Arrays.sort(nums);

        // Pehle negative numbers ko positive karo
        for (int i = 0; i < nums.length && k > 0; i++) {

            if (nums[i] < 0) {
                nums[i] = -nums[i];
                k--;
            }
        }

        // Ab sum aur minimum value find karo
        int sum = 0;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            min = Math.min(min, nums[i]);
        }

        // Agar odd operations bache hain,
        // minimum number ko flip karna padega
        if (k % 2 == 1) {
            sum -= 2 * min;
        }

        return sum;
    }
}