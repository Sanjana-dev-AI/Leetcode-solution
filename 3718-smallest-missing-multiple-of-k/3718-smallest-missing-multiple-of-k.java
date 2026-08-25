class Solution {
    public int missingMultiple(int[] nums, int k) {
        HashSet<Integer> set=new HashSet<>();
        // Store all numbers in the set
        for(int num: nums){
            set.add(num);
        }
        // check k,2k,3k,...
        int multiple=k;
        while(set.contains(multiple)){
            multiple=multiple+k;
        }

       return multiple; 
    }
}