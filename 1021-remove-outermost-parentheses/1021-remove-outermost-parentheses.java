
class Solution {
    public String removeOuterParentheses(String s) {

        StringBuilder ans = new StringBuilder();
        int count = 0;

        for (char ch : s.toCharArray()) {

            if (ch == '(') {
                count++;

                // Outermost '(' ko skip karo
                if (count > 1) {
                    ans.append(ch);
                }
            }

            else {
                count--;

                // Outermost ')' ko skip karo
                if (count > 0) {
                    ans.append(ch);
                }
            }
        }

        return ans.toString();
    }
}
