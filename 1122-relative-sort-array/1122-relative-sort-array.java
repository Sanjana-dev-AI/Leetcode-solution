import java.util.*;

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Frequency count of arr1
        for (int num : arr1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int index = 0;

        // First: elements according to arr2 order
        for (int num : arr2) {
            int count = map.get(num);

            while (count > 0) {
                arr1[index++] = num;
                count--;
            }

            map.remove(num);
        }

        // Remaining elements
        ArrayList<Integer> remaining = new ArrayList<>();

        for (int num : map.keySet()) {
            int count = map.get(num);

            while (count > 0) {
                remaining.add(num);
                count--;
            }
        }

        // Remaining elements ascending order
        Collections.sort(remaining);

        for (int num : remaining) {
            arr1[index++] = num;
        }

        return arr1;
    }
}