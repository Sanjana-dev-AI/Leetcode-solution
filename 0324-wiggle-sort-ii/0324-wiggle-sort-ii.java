

class Solution {
    public void wiggleSort(int[] nums) {
        PriorityQueue<Integer> small = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> large = new PriorityQueue<>(Collections.reverseOrder());

        int[] temp = nums.clone();
        Arrays.sort(temp);

        int n = nums.length;

        for (int i = 0; i <= (n - 1) / 2; i++) {
            small.offer(temp[i]);
        }

        for (int i = (n + 1) / 2; i < n; i++) {
            large.offer(temp[i]);
        }

        for (int i = 0; i < n; i += 2) {
            nums[i] = small.poll();
        }

        for (int i = 1; i < n; i += 2) {
            nums[i] = large.poll();
        }
    }
}