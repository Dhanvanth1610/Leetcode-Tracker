# Last updated: 12/7/2026, 12:38:59 PM
1class Solution:
2    def arrayRankTransform(self, arr):
3        rank_map = {}
4        rank = 1
5
6        for val in sorted(set(arr)):
7            rank_map[val] = rank
8            rank += 1
9
10        result = [rank_map[val] for val in arr]
11
12        return result