class Solution {
    public int repeatedStringMatch(String a, String b) {

        StringBuilder sb = new StringBuilder();
        int count = 0;

        // Repeat until length is at least b's length
        while (sb.length() < b.length()) {
            sb.append(a);
            count++;
        }

        // Check if b is present
        if (sb.toString().contains(b)) {
            return count;
        }

        // One extra repetition can make b fit across the boundary
        sb.append(a);
        count++;

        if (sb.toString().contains(b)) {
            return count;
        }

        return -1;
    }
}