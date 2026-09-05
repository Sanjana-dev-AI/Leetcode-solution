class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n=nums.length;
        int preFixMax[]=new int [n];
        preFixMax[0]=nums[0];
        for(int i=1;i<n;i++){
            preFixMax[i]=Math.max(preFixMax[i-1],nums[i]);
        }
        // Step 2: Traverse from right to left
        int suffixMin = nums[n - 1];
        int answer = -1;  
        for (int i = n - 1; i >= 0; i--) {
            suffixMin = Math.min(suffixMin, nums[i]);

            if (preFixMax[i] - suffixMin <= k) {
                answer = i;
            }
        }
        return answer;
    }
}