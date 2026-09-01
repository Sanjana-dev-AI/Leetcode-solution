class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int n=nums.length;
        int ans=1;
        int dec=1;
        int inc=1;
        for(int i=0;i<n-1;i++){
            if(nums[i]>nums[i+1]){
                inc++;
                dec=1;
            }
            else if(nums[i]<nums[i+1]){
                inc=1;
                dec++;
            }
            else{
                inc=1;
                dec=1;
            }
            ans=Math.max(ans,Math.max(dec,inc));
        }
        return ans;
    }
}