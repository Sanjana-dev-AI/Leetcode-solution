class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int n=nums.length;
        int count[]=new int[n];
        for(int i=0;i<n;i++){
          count[nums[i]]++;  
        }
        int ans[]=new int [2];
        int j=0;
        for(int i=0;i<count.length;i++){
            if(count[i]==2){
                ans[j]=i;
                j++;
            }
        }
        return ans;
    }
}