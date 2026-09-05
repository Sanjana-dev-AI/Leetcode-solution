class Solution {
    public long sumScores(String s) {
        int n = s.length();

        // z[i] = longest common prefix length
        // between s and s.substring(i)
        int[] z = new int[n];

        int left = 0;
        int right = 0;

        // Z-Algorithm
        for (int i = 1; i < n; i++) {

            // Agar i current Z-box ke andar hai,
            // to previously calculated value use kar sakte hain.
            if (i <= right) {
                z[i] = Math.min(right - i + 1, z[i - left]);
            }

            // Ab characters ko match karte hain.
            while (i + z[i] < n &&
                   s.charAt(z[i]) == s.charAt(i + z[i])) {
                z[i]++;
            }

            // Agar current match right se aage chala gaya,
            // to Z-box update karo.
            if (i + z[i] - 1 > right) {
                left = i;
                right = i + z[i] - 1;
            }
        }

        // Har suffix ka score:
        // i = 0 -> poora string itself, score = n
        long answer = n;

        // Baaki suffixes ke scores z[i] hain.
        for (int i = 1; i < n; i++) {
            answer += z[i];
        }

        return answer;
    }
}