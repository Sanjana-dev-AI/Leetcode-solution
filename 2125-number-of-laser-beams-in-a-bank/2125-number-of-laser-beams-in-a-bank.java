
class Solution {
    public int numberOfBeams(String[] bank) {
        List<Integer> ans = new ArrayList<>();
        
        // 1. Count '1's in each row and store non-zero counts
        for (String str : bank) {
            // Using standard loop for speed and simplicity
            int c = 0;
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == '1') {
                    c++;
                }
            }
            if (c != 0) {
                ans.add(c);
            }
        }
        
        // 2. Multiply adjacent non-empty row counts to get the beams
        int totalBeams = 0;
        for (int i = 0; i < ans.size() - 1; i++) {
            totalBeams += ans.get(i) * ans.get(i + 1);
        }
        
        return totalBeams;
    }
}
