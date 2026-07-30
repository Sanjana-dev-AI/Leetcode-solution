
class Solution {

    List<Integer>[] graph;
    int ans = 0;

    public int countGoodNodes(int[][] edges) {

        int n = edges.length + 1;

        graph = new ArrayList[n];

        for (int i = 0; i < n; i++)
            graph[i] = new ArrayList<>();

        for (int[] e : edges) {
            graph[e[0]].add(e[1]);
            graph[e[1]].add(e[0]);
        }

        dfs(0, -1);

        return ans;
    }

    private int dfs(int node, int parent) {

        int size = 1;

        int expected = -1;

        boolean good = true;

        for (int child : graph[node]) {

            if (child == parent)
                continue;

            int childSize = dfs(child, node);

            if (expected == -1)
                expected = childSize;
            else if (expected != childSize)
                good = false;

            size += childSize;
        }

        if (good)
            ans++;

        return size;
    }
}