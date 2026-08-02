class Solution {
    public int removeDuplicates(int[] nums) {
        int k = 0; // next valid position
        for (int i = 0; i < nums.length; i++) {
            // Agar 2 elements se kam hain ya current element allowed hai
            if (k < 2 || nums[i] != nums[k - 2]) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}