class Solution {
    public int sumCounts(int[] nums) {
        long MOD = 1_000_000_007L;
        int n = nums.length;

        long[] tree = new long[4 * n];
        long[] lazy = new long[4 * n];
        long[] sum = new long[4 * n];

        long ans = 0;
        int[] last = new int[100001];
        java.util.Arrays.fill(last, -1);

        for (int i = 0; i < n; i++) {
            int x = nums[i];
            int prev = last[x];

            // Distinct counts for subarrays ending at i:
            // increment the range [prev + 1, i].
            update(1, 0, n - 1, prev + 1, i, 1, n, tree, lazy, sum, MOD);

            // Sum of squares of distinct counts for subarrays ending at i.
            ans = (ans + query(1, 0, n - 1, 0, i, n, tree, lazy, sum, MOD)) % MOD;

            last[x] = i;
        }

        return (int) ans;
    }

    private void update(int node, int l, int r, int ql, int qr,
                        long val, int n, long[] tree, long[] lazy,
                        long[] sum, long MOD) {
        if (ql > r || qr < l) return;

        if (ql <= l && r <= qr) {
            // Store sum of distinct counts and sum of their squares.
            long len = r - l + 1;
            sum[node] = (sum[node] + 2 * val * tree[node] + len * val * val) % MOD;
            tree[node] = (tree[node] + len * val) % MOD;
            lazy[node] += val;
            return;
        }

        push(node, l, r, n, tree, lazy, sum, MOD);
        int mid = (l + r) / 2;

        update(node * 2, l, mid, ql, qr, val, n, tree, lazy, sum, MOD);
        update(node * 2 + 1, mid + 1, r, ql, qr, val, n, tree, lazy, sum, MOD);

        tree[node] = (tree[node * 2] + tree[node * 2 + 1]) % MOD;
        sum[node] = (sum[node * 2] + sum[node * 2 + 1]) % MOD;
    }

    private void push(int node, int l, int r, int n, long[] tree,
                      long[] lazy, long[] sum, long MOD) {
        if (lazy[node] == 0 || l == r) return;

        long val = lazy[node];
        int mid = (l + r) / 2;

        apply(node * 2, l, mid, val, tree, lazy, sum, MOD);
        apply(node * 2 + 1, mid + 1, r, val, tree, lazy, sum, MOD);

        lazy[node] = 0;
    }

    private void apply(int node, int l, int r, long val,
                       long[] tree, long[] lazy, long[] sum, long MOD) {
        long len = r - l + 1;
        sum[node] = (sum[node] + 2 * val * tree[node] + len * val * val) % MOD;
        tree[node] = (tree[node] + len * val) % MOD;
        lazy[node] += val;
    }

    private long query(int node, int l, int r, int ql, int qr,
                       int n, long[] tree, long[] lazy,
                       long[] sum, long MOD) {
        if (ql > r || qr < l) return 0;

        if (ql <= l && r <= qr) {
            return sum[node];
        }

        push(node, l, r, n, tree, lazy, sum, MOD);
        int mid = (l + r) / 2;

        return (query(node * 2, l, mid, ql, qr, n, tree, lazy, sum, MOD)
              + query(node * 2 + 1, mid + 1, r, ql, qr, n, tree, lazy, sum, MOD)) % MOD;
    }
}