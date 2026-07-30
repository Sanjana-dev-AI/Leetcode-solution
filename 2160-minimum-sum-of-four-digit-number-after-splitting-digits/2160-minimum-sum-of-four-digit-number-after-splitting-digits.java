import java.util.Arrays;

class Solution {
    public int minimumSum(int num) {
        int arr[] = new int[4];

        int i = 0;
        while (num > 0 && i < 4) {
            int ld = num % 10;
            arr[i] = ld;
            num = num / 10;
            i++;
        }

        Arrays.sort(arr);

        int newNum1 = arr[0] * 10 + arr[2];
        int newNum2 = arr[1] * 10 + arr[3];

        return newNum1 + newNum2;
    }
}