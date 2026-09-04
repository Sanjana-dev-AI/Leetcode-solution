class Solution {
    public int countValidSubarrays(int[] nums, int x) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            long sum = 0;

            for (int j = i; j < nums.length; j++) {
                sum += nums[j];

                String str = String.valueOf(sum);

                int first = str.charAt(0) - '0';
                int last = str.charAt(str.length() - 1) - '0';

                if (first == x && last == x) {
                    count++;
                }
            }
        }

        return count;
    }
}