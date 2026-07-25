class Solution {
    public int minPairSum(int[] nums) {
        int n=nums.length;
        int ans=0;
        Arrays.sort(nums);
        for(int i=0;i<n ;i++){
            ans=Math.max(ans,nums[i]+nums[n-i-1]);
        }
        return ans;
    }
}