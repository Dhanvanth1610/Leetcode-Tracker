// Last updated: 12/7/2026, 11:27:15 AM
1class Solution {
2    public int minimumBuckets(String hamsters) {
3        int n = hamsters.length();
4        int count = 0;
5        int i = 0;
6        while (i < n) {
7            if (hamsters.charAt(i) == 'H') {
8                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
9                    count++;
10                    i += 3;
11                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
12                    count++;
13                    i++;
14                } else {
15                    return -1;
16                }
17            } else {
18                i++;
19            }
20        }
21        return count;
22    }
23}