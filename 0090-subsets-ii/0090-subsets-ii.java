import java.util.*;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        // Step 1: Sort array so duplicates come together
        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();

        // Step 2: Start backtracking
        backtrack(nums, 0, new ArrayList<>(), ans);

        return ans;
    }

    private void backtrack(int[] nums, int start, List<Integer> current, List<List<Integer>> ans) {

        // Every path is a valid subset, so add it
        ans.add(new ArrayList<>(current));

        // Try choosing every element
        for (int i = start; i < nums.length; i++) {

            // Skip duplicate elements at the same recursion level
            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }

            // Choose element
            current.add(nums[i]);

            // Move to next index
            backtrack(nums, i + 1, current, ans);

            // Remove element (backtrack)
            current.remove(current.size() - 1);
        }
    }
}