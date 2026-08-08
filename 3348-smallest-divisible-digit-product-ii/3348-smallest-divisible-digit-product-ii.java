class Solution {
private int[] dp;
private int B, C, D;
private static final int INF = 1 << 20;


private final int[] f2 = {0, 0, 1, 0, 2, 0, 1, 0, 3, 0};
private final int[] f3 = {0, 0, 0, 1, 0, 0, 1, 0, 0, 2};
private final int[] f5 = {0, 0, 0, 0, 0, 1, 0, 0, 0, 0};
private final int[] f7 = {0, 0, 0, 0, 0, 0, 0, 1, 0, 0};

private int id(int a, int b, int c, int d) {
    return (((a * B) + b) * C + c) * D + d;
}

private int get(int a, int b, int c, int d) {
    return dp[id(a, b, c, d)];
}

public String smallestNumber(String num, long t) {
    int[] primes = {2, 3, 5, 7};
    int[] need = new int[4];

    for (int i = 0; i < 4; i++) {
        while (t % primes[i] == 0) {
            need[i]++;
            t /= primes[i];
        }
    }

    if (t != 1) {
        return "-1";
    }

    int A = need[0];
    int BB = need[1];
    int CC = need[2];
    int DD = need[3];

    B = BB + 1;
    C = CC + 1;
    D = DD + 1;

    int totalStates = (A + 1) * B * C * D;
    dp = new int[totalStates];

    java.util.Arrays.fill(dp, INF);
    dp[0] = 0;

    for (int a = 0; a <= A; a++) {
        for (int b = 0; b <= BB; b++) {
            for (int c = 0; c <= CC; c++) {
                for (int d = 0; d <= DD; d++) {
                    if (a == 0 && b == 0 && c == 0 && d == 0) {
                        continue;
                    }

                    int best = INF;

                    for (int x = 2; x <= 9; x++) {
                        int na = Math.max(0, a - f2[x]);
                        int nb = Math.max(0, b - f3[x]);
                        int nc = Math.max(0, c - f5[x]);
                        int nd = Math.max(0, d - f7[x]);

                        int v = get(na, nb, nc, nd);

                        if (v < INF) {
                            best = Math.min(best, v + 1);
                        }
                    }

                    dp[id(a, b, c, d)] = best;
                }
            }
        }
    }

    int n = num.length();

    int[] p2 = new int[n + 1];
    int[] p3 = new int[n + 1];
    int[] p5 = new int[n + 1];
    int[] p7 = new int[n + 1];

    int firstZero = n;

    for (int i = 0; i < n; i++) {
        int x = num.charAt(i) - '0';

        p2[i + 1] = p2[i];
        p3[i + 1] = p3[i];
        p5[i + 1] = p5[i];
        p7[i + 1] = p7[i];

        if (x == 0) {
            if (firstZero == n) {
                firstZero = i;
            }
        } else {
            p2[i + 1] += f2[x];
            p3[i + 1] += f3[x];
            p5[i + 1] += f5[x];
            p7[i + 1] += f7[x];
        }
    }

    boolean validOriginal = firstZero == n &&
            p2[n] >= A &&
            p3[n] >= BB &&
            p5[n] >= CC &&
            p7[n] >= DD;

    if (validOriginal) {
        return num;
    }

    for (int pos = n - 1; pos >= 0; pos--) {
        if (pos > firstZero) {
            continue;
        }

        int prefix2 = p2[pos];
        int prefix3 = p3[pos];
        int prefix5 = p5[pos];
        int prefix7 = p7[pos];

        int current = num.charAt(pos) - '0';
        int remaining = n - pos - 1;

        for (int x = current + 1; x <= 9; x++) {
            int r2 = Math.max(0, A - prefix2 - f2[x]);
            int r3 = Math.max(0, BB - prefix3 - f3[x]);
            int r5 = Math.max(0, CC - prefix5 - f5[x]);
            int r7 = Math.max(0, DD - prefix7 - f7[x]);

            if (get(r2, r3, r5, r7) <= remaining) {
                String suffix = build(
                        remaining,
                        r2,
                        r3,
                        r5,
                        r7
                );

                StringBuilder ans = new StringBuilder(n);
                ans.append(num, 0, pos);
                ans.append((char) ('0' + x));
                ans.append(suffix);

                return ans.toString();
            }
        }
    }

    int minRequired = get(A, BB, CC, DD);

    if (minRequired >= INF) {
        return "-1";
    }

    int length = Math.max(n + 1, minRequired);

    return build(length, A, BB, CC, DD);
}

private String build(int length, int a, int b, int c, int d) {
    StringBuilder ans = new StringBuilder(length);

    for (int pos = 0; pos < length; pos++) {
        int left = length - pos - 1;

        for (int x = 1; x <= 9; x++) {
            int na = Math.max(0, a - f2[x]);
            int nb = Math.max(0, b - f3[x]);
            int nc = Math.max(0, c - f5[x]);
            int nd = Math.max(0, d - f7[x]);

            if (get(na, nb, nc, nd) <= left) {
                ans.append((char) ('0' + x));

                a = na;
                b = nb;
                c = nc;
                d = nd;

                break;
            }
        }
    }

    return ans.toString();
}


}
