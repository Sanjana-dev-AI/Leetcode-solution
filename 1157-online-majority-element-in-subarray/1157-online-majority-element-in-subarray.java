import java.util.*;

class MajorityChecker {

    int[] arr;
    int[] candidate;
    int[] count;
    HashMap<Integer, ArrayList<Integer>> map;

    public MajorityChecker(int[] arr) {
        this.arr = arr;
        int n = arr.length;

        map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
        }

        candidate = new int[4 * n];
        count = new int[4 * n];

        build(1, 0, n - 1);
    }

    private void build(int node, int l, int r) {
        if (l == r) {
            candidate[node] = arr[l];
            count[node] = 1;
            return;
        }

        int mid = l + (r - l) / 2;

        build(node * 2, l, mid);
        build(node * 2 + 1, mid + 1, r);

        merge(node, node * 2, node * 2 + 1);
    }

    private void merge(int node, int left, int right) {
        if (candidate[left] == candidate[right]) {
            candidate[node] = candidate[left];
            count[node] = count[left] + count[right];
        } 
        else if (count[left] > count[right]) {
            candidate[node] = candidate[left];
            count[node] = count[left] - count[right];
        } 
        else {
            candidate[node] = candidate[right];
            count[node] = count[right] - count[left];
        }
    }

    public int query(int left, int right, int threshold) {

        int[] result = queryTree(
            1, 0, arr.length - 1, left, right
        );

        int candidateValue = result[0];

        if (candidateValue == -1) {
            return -1;
        }

        ArrayList<Integer> positions = map.get(candidateValue);

        int start = lowerBound(positions, left);
        int end = upperBound(positions, right);

        int frequency = end - start;

        if (frequency >= threshold) {
            return candidateValue;
        }

        return -1;
    }

    private int[] queryTree(
        int node, int l, int r, int ql, int qr) {

        if (qr < l || r < ql) {
            return new int[]{-1, 0};
        }

        if (ql <= l && r <= qr) {
            return new int[]{candidate[node], count[node]};
        }

        int mid = l + (r - l) / 2;

        int[] left = queryTree(
            node * 2, l, mid, ql, qr
        );

        int[] right = queryTree(
            node * 2 + 1, mid + 1, r, ql, qr
        );

        if (left[1] == 0) {
            return right;
        }

        if (right[1] == 0) {
            return left;
        }

        if (left[0] == right[0]) {
            return new int[]{
                left[0],
                left[1] + right[1]
            };
        }

        if (left[1] > right[1]) {
            return new int[]{
                left[0],
                left[1] - right[1]
            };
        }

        return new int[]{
            right[0],
            right[1] - left[1]
        };
    }

    private int lowerBound(ArrayList<Integer> list, int target) {
        int l = 0;
        int r = list.size();

        while (l < r) {
            int mid = l + (r - l) / 2;

            if (list.get(mid) >= target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        return l;
    }

    private int upperBound(ArrayList<Integer> list, int target) {
        int l = 0;
        int r = list.size();

        while (l < r) {
            int mid = l + (r - l) / 2;

            if (list.get(mid) > target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        return l;
    }
}

/**
 * Your MajorityChecker object will be instantiated and called as such:
 * MajorityChecker obj = new MajorityChecker(arr);
 * int param_1 = obj.query(left,right,threshold);
 */

