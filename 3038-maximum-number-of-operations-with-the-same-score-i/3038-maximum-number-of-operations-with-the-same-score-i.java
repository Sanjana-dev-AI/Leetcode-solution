class Solution {
    public int maxOperations(int[] nums) {
        int n=nums.length;
       int  end=n-1;
        int i=0;
        int j=1;
        int ans=nums[i]+nums[j];
        int count=0;
        while(j<n){
            int res=nums[i]+nums[j];
            if(ans==res){
                count++;
            }
            i=i+2;
            j=j+2;
        }
       return count; 
    }
}