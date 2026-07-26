class Solution {
    public int firstUniqueFreq(int[] nums) {
        int n = nums.length;
        int ans = -1;

        HashMap<Integer, Integer> freq = new HashMap<>();
        HashMap<Integer, Integer> count = new HashMap<>();

        // Count frequency of each number
        for (int i = 0; i < n; i++) {
            freq.put(nums[i], freq.getOrDefault(nums[i], 0) + 1);
        }

        // Count how many numbers have each frequency
        for (int f : freq.values()) {
            count.put(f, count.getOrDefault(f, 0) + 1);
        }

        // Return first element whose frequency is unique
        for (int i = 0; i < n; i++) {
            if (count.get(freq.get(nums[i])) == 1) {
                ans = nums[i];
                break;
            }
        }

        return ans;
    }
}