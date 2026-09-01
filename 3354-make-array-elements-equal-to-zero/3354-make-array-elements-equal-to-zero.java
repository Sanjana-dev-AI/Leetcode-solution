class Solution {
    public int countValidSelections(int[] nums) {
        int n = nums.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] != 0) {
                continue;
            }

            // Try left
            if (check(nums, i, -1)) {
                ans++;
            }

            // Try right
            if (check(nums, i, 1)) {
                ans++;
            }
        }
        return ans;
    }

    public boolean check(int[] nums, int start, int direction) {
        int n = nums.length;
        int[] arr = nums.clone();
        int curr = start;

        while (curr >= 0 && curr < n) {
            if (arr[curr] == 0) {
                curr += direction;
            } 
            else {
                arr[curr]--;
                direction = -direction;
                curr += direction;
            }
        }

        // Check whether all elements became 0
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                return false;
            }
        }
        return true;
    }
}