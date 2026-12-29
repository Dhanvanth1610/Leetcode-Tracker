// Last updated: 12/29/2026, 9:40:32 PM
1class Solution {
2    public int maxProfit(int n, int[][] edges, int[] score) {
3        int[] pre = new int[n];
4        for (int[] e : edges) {
5            pre[e[1]] |= (1 << e[0]);
6        }
7        int N = 1 << n;
8        int[] dp = new int[N];
9        java.util.Arrays.fill(dp, -1);
10        dp[0] = 0;
11        for (int mask = 0; mask < N; mask++) {
12            if (dp[mask] < 0) continue;
13            int pos = Integer.bitCount(mask) + 1;
14            for (int i = 0; i < n; i++) {
15                if ((mask & (1 << i)) != 0) continue;
16                if ((pre[i] & mask) != pre[i]) continue;
17                int nmask = mask | (1 << i);
18                dp[nmask] = Math.max(dp[nmask], dp[mask] + score[i] * pos);
19            }
20        }
21        return dp[N - 1];
22    }
23}