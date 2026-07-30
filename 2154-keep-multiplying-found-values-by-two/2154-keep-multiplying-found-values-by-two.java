import java.util.HashSet;

class Solution {
    public int findFinalValue(int[] nums, int original) {

        HashSet<Integer> set = new HashSet<>();

        // Store all numbers in HashSet
        for (int num : nums) {
            set.add(num);
        }

        // Keep doubling while original exists
        while (set.contains(original)) {
            original *= 2;
        }

        return original;
    }
}