class Solution {
    public int maxFreqSum(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        // frequency count
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int maxVowel=0;
        int maxConsonant=0;
        // find the max freq
        for(char ch:map.keySet()){
            int freq=map.get(ch);
            if (ch == 'a' || ch == 'e' || ch == 'i' || 
                ch == 'o' || ch == 'u'){
                   maxVowel = Math.max(maxVowel, freq); 
                }
                else {
                maxConsonant = Math.max(maxConsonant, freq);
            }
        }
         return maxVowel + maxConsonant;
    }
}