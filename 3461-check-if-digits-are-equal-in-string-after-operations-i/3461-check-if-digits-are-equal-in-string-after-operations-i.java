class Solution {
    public boolean hasSameDigits(String s) {

        while (s.length() > 2) {

            StringBuilder sb = new StringBuilder();

            char[] arr = s.toCharArray();

            for (int i = 0; i < arr.length - 1; i++) {

                int first = arr[i] - '0';
                int second = arr[i + 1] - '0';

                int sum = (first + second) % 10;

                sb.append(sum);
            }

            s = sb.toString();
        }

        return s.charAt(0) == s.charAt(1);
    }
}