class Solution {

    private int[] colorTree(int n, int[][] edges, int[] cnt) {
        List<Integer>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] e : edges) {
            graph[e[0]].add(e[1]);
            graph[e[1]].add(e[0]);
        }

        int[] color = new int[n];
        Arrays.fill(color, -1);

        Queue<Integer> q = new LinkedList<>();
        q.offer(0);
        color[0] = 0;

        while (!q.isEmpty()) {
            int u = q.poll();
            cnt[color[u]]++;

            for (int v : graph[u]) {
                if (color[v] == -1) {
                    color[v] = color[u] ^ 1;
                    q.offer(v);
                }
            }
        }

        return color;
    }

    public int[] maxTargetNodes(int[][] edges1, int[][] edges2) {
        int n = edges1.length + 1;
        int m = edges2.length + 1;

        int[] cnt1 = new int[2];
        int[] cnt2 = new int[2];

        int[] color1 = colorTree(n, edges1, cnt1);
        colorTree(m, edges2, cnt2);

        int best = Math.max(cnt2[0], cnt2[1]);

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = cnt1[color1[i]] + best;
        }

        return ans;
    }
}