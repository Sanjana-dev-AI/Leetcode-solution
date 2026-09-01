class Solution {
    public int[] findXSum(int[] nums, int k, int x) {

        int n = nums.length;

        int[] result = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {

            // Frequency array
            int[] count = new int[51];

            // k size ki window ka frequency count
            for (int j = i; j < i + k; j++) {
                count[nums[j]]++;
            }

            // x elements select karne hain
            int sum = 0;

            for (int p = 0; p < x; p++) {

                int maxFreq = 0;
                int maxValue = -1;

                for (int j = 1; j <= 50; j++) {

                    if (count[j] > maxFreq ||
                       (count[j] == maxFreq && j > maxValue)) {

                        maxFreq = count[j];
                        maxValue = j;
                    }
                }

                if (maxValue == -1) {
                    break;
                }

                sum += maxValue * maxFreq;

                // Is value ko dobara select nahi karna
                count[maxValue] = 0;
            }

            result[i] = sum;
        }

        return result;
    }
}