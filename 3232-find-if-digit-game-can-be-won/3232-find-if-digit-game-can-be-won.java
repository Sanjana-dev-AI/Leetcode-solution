class Solution {
    public boolean canAliceWin(int[] nums) {

        int single = 0;
        int total = 0;

        for (int num : nums) {
            total += num;

            if (num < 10) {
                single += num;
            }
        }

        int doub = total - single;

        return single > doub || doub > single;
    }
}