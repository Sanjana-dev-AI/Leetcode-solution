class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();

        backtrack(candidates, target, 0, new ArrayList<>(), ans);

        return ans;
    }

    private void backtrack(
        int[] candidates,
        int target,
        int start,
        List<Integer> current,
        List<List<Integer>> ans
    ) {

        // Target exactly 0 ho gaya
        if (target == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }

        // Har candidate try karo
        for (int i = start; i < candidates.length; i++) {

            // Agar number target se bada hai,
            // to isko choose nahi kar sakte
            if (candidates[i] > target) {
                continue;
            }

            // Candidate choose karo
            current.add(candidates[i]);

            // i se hi dobara start:
            // same number multiple times use kar sakte hain
            backtrack(
                candidates,
                target - candidates[i],
                i,
                current,
                ans
            );

            // Undo choice (backtracking)
            current.remove(current.size() - 1);
        }
    }
}