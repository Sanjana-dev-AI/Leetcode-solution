class Solution {
    public int[] minBitwiseArray(List<Integer> nums) {
        int n=nums.size();
        int ans[]=new int[n];
        for(int i=0;i<n;i++){
            int min=-1;
            for(int x=0;x<nums.get(i);x++){
                if((x|(x+1))==nums.get(i)){
                    min=x;
                    break;
                }
            }
            ans[i]=min;
        }
        return ans;
    }
}