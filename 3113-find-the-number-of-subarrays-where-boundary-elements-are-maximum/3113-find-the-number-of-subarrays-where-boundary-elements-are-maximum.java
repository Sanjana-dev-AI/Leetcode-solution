class Solution {
    public long numberOfSubarrays(int[] nums) {

        long ans = 0;

        // stack: value, count
        int[][] stack = new int[nums.length][2];
        int top = -1;

        for (int num : nums) {

            // jo values num se chhoti hain wo ab maximum nahi ban sakti
            while (top >= 0 && stack[top][0] < num) {
                top--;
            }

            if (top >= 0 && stack[top][0] == num) {

                // purane same maximum + current single element
                ans += stack[top][1] + 1;

                stack[top][1]++;

            } else {

                // current element ka single subarray
                ans++;

                top++;
                stack[top][0] = num;
                stack[top][1] = 1;
            }
        }

        return ans;
    }
}