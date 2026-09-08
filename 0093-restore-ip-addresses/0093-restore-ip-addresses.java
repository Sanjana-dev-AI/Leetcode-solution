class Solution {
    List<String> ans = new ArrayList<>();

    public List<String> restoreIpAddresses(String s) {
        if (s.length() < 4 || s.length() > 12) {
            return ans;
        }

        solve(s, 0, 0, "");
        return ans;
    }

    void solve(String s, int index, int count, String ip) {

        // 4 parts complete
        if (count == 4) {
            if (index == s.length()) {
                ans.add(ip.substring(0, ip.length() - 1));
            }
            return;
        }

        // Try 1, 2, or 3 digits
        for (int len = 1; len <= 3; len++) {

            if (index + len > s.length()) {
                break;
            }

            String part = s.substring(index, index + len);

            // Leading zero
            if (part.length() > 1 && part.charAt(0) == '0') {
                break;
            }

            // Value > 255
            if (Integer.parseInt(part) > 255) {
                break;
            }

            solve(
                s,
                index + len,
                count + 1,
                ip + part + "."
            );
        }
    }
}
