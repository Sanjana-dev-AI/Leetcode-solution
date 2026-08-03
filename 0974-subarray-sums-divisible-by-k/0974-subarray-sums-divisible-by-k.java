class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        // Initial remainder 0
        map.put(0,1);
        int prefixSum=0;
        int count=0;
        for(int num:nums){
            prefixSum=prefixSum+num;
            int rem=prefixSum%k;
            // handel negative remainder
            if(rem<0){
                rem=rem+k;
            }
            // if same remainder seen before
            if(map.containsKey(rem)){
                count=count+map.get(rem);
            }
            // inc freq
            map.put(rem,map.getOrDefault(rem,0)+1);
        }
        return count;
    }
}