class Solution {
    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length;

        long base = 1000003;
        long mod = 1_000_000_007L;

        long[] prefix = new long[n + 1];
        long[] power = new long[n + 1];

        power[0] = 1;

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = (prefix[i] * base + nums[i]) % mod;
            power[i + 1] = (power[i] * base) % mod;
        }

        int left = 1, right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (hasUnique(nums, mid, prefix, power, base, mod)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    private boolean hasUnique(
        int[] nums,
        int len,
        long[] prefix,
        long[] power,
        long base,
        long mod
    ) {
        HashMap<Long, Integer> map = new HashMap<>();

        for (int i = 0; i + len <= nums.length; i++) {

            long hash = (
                prefix[i + len]
                - (prefix[i] * power[len]) % mod
                + mod
            ) % mod;

            map.put(hash, map.getOrDefault(hash, 0) + 1);
        }

        for (int count : map.values()) {
            if (count == 1) {
                return true;
            }
        }

        return false;
    }
}