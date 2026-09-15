
class Solution {
    public boolean isSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int i = 0;
        int j = 0;
        int count = 0;
        if(n==0){
            return true;
        }

        while (i < n && j < m) {

            if (s.charAt(i) == t.charAt(j)) {
                count++;
                i++;

                if (count == n) {
                    return true;
                }
            }

            j++;
        }

        return false;
    }
}
