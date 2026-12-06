// Last updated: 12/6/2026, 8:30:58 PM
1import java.util.*;
2
3class Solution {
4    public int[][] validArrangement(int[][] pairs) {
5        Map<Integer, Deque<Integer>> adj = new HashMap<>();
6        Map<Integer, Integer> balance = new HashMap<>();
7
8        for (int[] edge : pairs) {
9            adj.computeIfAbsent(edge[0], k -> new ArrayDeque<>()).push(edge[1]);
10            balance.put(edge[0], balance.getOrDefault(edge[0], 0) + 1);
11            balance.put(edge[1], balance.getOrDefault(edge[1], 0) - 1);
12        }
13
14        int start = pairs[0][0];
15        for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
16            if (entry.getValue() == 1) {
17                start = entry.getKey();
18                break;
19            }
20        }
21
22        int[][] result = new int[pairs.length][2];
23        int write_idx = pairs.length - 1;
24        Deque<Integer> st = new ArrayDeque<>();
25        st.push(start);
26
27        int prev_node = -1;
28        boolean has_prev = false;
29
30        while (!st.isEmpty()) {
31            int curr = st.peek();
32            Deque<Integer> neighbors = adj.get(curr);
33            if (neighbors != null && !neighbors.isEmpty()) {
34                int next = neighbors.pop();
35                st.push(next);
36            } else {
37                st.pop();
38                if (has_prev) {
39                    result[write_idx--] = new int[]{curr, prev_node};
40                }
41                prev_node = curr;
42                has_prev = true;
43            }
44        }
45
46        return result;
47    }
48}