
class Solution {
    public List<Boolean> camelMatch(String[] q, String p) {

        List<Boolean> ans = new ArrayList<>();

        for (int i = 0; i < q.length; i++) {

            String word = q[i];
            boolean found = true;
            int j = 0;

            for (int k = 0; k < word.length(); k++) {

                char ch = word.charAt(k);

                if (j < p.length() && ch == p.charAt(j)) {
                    j++;
                }
                else if (Character.isUpperCase(ch)) {
                    found = false;
                    break;
                }
            }

            if (j != p.length()) {
                found = false;
            }

            ans.add(found);
        }

        return ans;
    }
}
