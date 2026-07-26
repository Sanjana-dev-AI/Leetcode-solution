class Solution {

    private boolean check(int red, int blue, int height, boolean startRed) {

        int redNeed = 0;
        int blueNeed = 0;

        for (int row = 1; row <= height; row++) {

            if (startRed) {
                redNeed += row;
            } else {
                blueNeed += row;
            }

            startRed = !startRed;
        }

        return redNeed <= red && blueNeed <= blue;
    }

    public int maxHeightOfTriangle(int red, int blue) {

        int ans = 0;
        int total = red + blue;

        for (int height = 1; ; height++) {

            int required = height * (height + 1) / 2;

            if (required > total) {
                break;
            }

            if (check(red, blue, height, true) ||
                check(red, blue, height, false)) {

                ans = height;
            }
        }

        return ans;
    }
}