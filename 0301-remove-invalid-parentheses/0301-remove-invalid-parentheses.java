import java.util.*;

class Solution {
    Set<String> result = new HashSet<>();

    public List<String> removeInvalidParentheses(String s) {

        int leftRemove = 0, rightRemove = 0;

        // Count minimum removals needed
        for (char c : s.toCharArray()) {
            if (c == '(') {
                leftRemove++;
            } else if (c == ')') {
                if (leftRemove > 0)
                    leftRemove--;
                else
                    rightRemove++;
            }
        }

        dfs(s, 0, leftRemove, rightRemove);

        return new ArrayList<>(result);
    }

    private void dfs(String s, int start, int leftRemove, int rightRemove) {

        if (leftRemove == 0 && rightRemove == 0) {
            if (isValid(s)) {
                result.add(s);
            }
            return;
        }

        for (int i = start; i < s.length(); i++) {

            // Skip duplicate removals
            if (i != start && s.charAt(i) == s.charAt(i - 1))
                continue;

            char c = s.charAt(i);

            // Remove '('
            if (leftRemove > 0 && c == '(') {
                dfs(
                    s.substring(0, i) + s.substring(i + 1),
                    i,
                    leftRemove - 1,
                    rightRemove
                );
            }

            // Remove ')'
            if (rightRemove > 0 && c == ')') {
                dfs(
                    s.substring(0, i) + s.substring(i + 1),
                    i,
                    leftRemove,
                    rightRemove - 1
                );
            }
        }
    }

    private boolean isValid(String s) {
        int balance = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                balance++;
            } else if (c == ')') {
                if (balance == 0)
                    return false;
                balance--;
            }
        }

        return balance == 0;
    }
}