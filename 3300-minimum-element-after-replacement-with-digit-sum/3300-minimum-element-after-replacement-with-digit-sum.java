class Solution {
    public int minElement(int[] nums) {
        int n=nums.length;
        int res=nums[0];
        
        for(int i=0;i<n;i++){
            int ans=nums[i];
            int add=0;
            while(ans>0){
                 int firstD=ans%10;
                 add=add+firstD;
                ans=ans/10;

            }
            res=Math.min(res,add);
            
            
        }

        return res;
        
    }
}