import java.util.*;

class Solution {
    public int maxArea(int h, int w, int[] horizontalCuts, int[] verticalCuts) {
        List<Integer> hc = new ArrayList<>();
        List<Integer> vc = new ArrayList<>();

        // Add boundaries
        hc.add(0);
        hc.add(h);
        vc.add(0);
        vc.add(w);

        // Add all cuts
        for (int cut : horizontalCuts) {
            hc.add(cut);
        }

        for (int cut : verticalCuts) {
            vc.add(cut);
        }

        // Sort the cuts
        Collections.sort(hc);
        Collections.sort(vc);

        // Find maximum horizontal gap
        long maxH = 0;
        for (int i = 1; i < hc.size(); i++) {
            maxH = Math.max(maxH, hc.get(i) - hc.get(i - 1));
        }

        // Find maximum vertical gap
        long maxV = 0;
        for (int i = 1; i < vc.size(); i++) {
            maxV = Math.max(maxV, vc.get(i) - vc.get(i - 1));
        }

        long mod = 1_000_000_007;

        return (int) ((maxH * maxV) % mod);
    }
}