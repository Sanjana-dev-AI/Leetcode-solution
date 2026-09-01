class Solution {

    public int sumOfEncryptedInt(int[] nums) {

        int i = 0;
        int j = 1;
        int n = nums.length;

        int ans = 0;
        int res = 0;
        int res1 = 0;

        for (i = 0; i < n; i++) {

            // Single digit number
            if (nums[i] / 10 == 0) {

                ans = nums[i];

                res = res + ans;
            }

            // 2 or more digit number
            else {

                int num = nums[i];

                int max = 0;
                int count = 0;

                // Find largest digit
                while (num > 0) {
                    int digit = num % 10;
                    if (digit > max) {
                        max = digit;
                    }
                    num = num / 10;
                    count++;
                }
                // Create encrypted number
                int encrypted = 0;

                for (j = 0; j < count; j++) {
                    encrypted = encrypted * 10 + max;
                }
                res1 = res1 + encrypted;
            }
        }
        return res + res1;
    }
}