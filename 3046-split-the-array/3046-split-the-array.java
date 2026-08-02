class Solution {
    public boolean isPossibleToSplit(int[] nums) {
        int n=nums.length/2;
        int arr1[]=new int[n];
        int arr2[]=new int[n];
        int count[]=new int[101];
        for(int i=0;i<nums.length;i++){
            count[nums[i]]++;
        }
       for(int i=0;i<101;i++){
        if(count[i]>2){
          return false;
        }

       }

       return true;
        
    }
}