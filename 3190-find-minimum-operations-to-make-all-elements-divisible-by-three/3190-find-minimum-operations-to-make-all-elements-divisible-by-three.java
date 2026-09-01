class Solution {
    public int minimumOperations(int[] nums) {
        int n=nums.length;
        int count=0;
        int ans1=0;
        int ans2=0;
        for(int i=0;i<n;i++){
            ans1 = (nums[i] + 1) % 3;
            ans2 = (nums[i] - 1) % 3;
            if( ans1==0 || ans2==0){
                count++;
            }
            else{
                continue;
            }
        }
        return count;
    }
}