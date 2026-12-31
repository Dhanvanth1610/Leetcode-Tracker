# Last updated: 12/31/2026, 9:13:47 AM
1class Solution:
2    def reverseString(self, s):
3
4        start = 0
5        end = len(s) - 1
6
7        while start <= end:
8
9            s[start], s[end] = s[end], s[start]
10
11            start += 1
12            end -= 1