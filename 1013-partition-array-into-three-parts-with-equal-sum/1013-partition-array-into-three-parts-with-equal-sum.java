class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {

        int totalSum = 0;

        // Total sum
        for (int i = 0; i < arr.length; i++) {
            totalSum += arr[i];
        }

        // Total sum 3 se divide nahi ho sakta
        if (totalSum % 3 != 0) {
            return false;
        }

        // Har part ka target sum
        int target = totalSum / 3;

        int sum = 0;
        int parts = 0;

        // Parts find karo
        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            if (sum == target) {
                parts++;
                sum = 0;
            }
        }

        // 3 ya usse zyada parts mil gaye
        return parts >= 3;
    }
}