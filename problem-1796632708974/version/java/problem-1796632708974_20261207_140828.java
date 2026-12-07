// Last updated: 12/7/2026, 2:08:28 PM
1class Solution {
2    static final int[] q = new int[45];
3
4    static {
5        int n = 0;
6        for (int i = 1; i < 10; i++)
7            q[n++] = i;
8        for (int i = 0; i < n; i++) {
9            int d = q[i] % 10;
10            if (d < 9) 
11                q[n++] = q[i] * 10 + d + 1;
12        }
13    }
14
15    public List<Integer> sequentialDigits(int low, int high) {
16        List<Integer> res = new ArrayList<>();
17
18        for (int x : q)
19            if (x >= low && x <= high)
20                res.add(x);
21
22        return res;
23    }
24}