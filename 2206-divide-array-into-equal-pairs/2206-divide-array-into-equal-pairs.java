class Solution {
    public boolean divideArray(int[] nums) {
        int n=nums.length;
        int freq[]=new int[501];
        for(int num:nums){
            freq[num]++;
        }
        for(int i=0;i<501;i++){
        if(freq[i]%2!=0){
            return false;
        }
        }
        return true;
    }
}