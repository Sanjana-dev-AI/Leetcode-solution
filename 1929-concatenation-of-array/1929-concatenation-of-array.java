class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int size=n*2;
        int count[]=new int[size];
        for(int i=0;i<nums.length;i++){
            count[i]=nums[i];
        }
        int m=0;
        for(int i=nums.length;i<size;i++){
            count[i]=nums[m];
            m++;
        }
        return count;
    }
}