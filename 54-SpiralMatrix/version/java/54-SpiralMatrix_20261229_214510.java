// Last updated: 12/29/2026, 9:45:10 PM
1class Solution {
2    public List<Integer> spiralOrder(int[][] matrix) {
3        int top = 0;
4        int bottom = matrix.length;
5        int left = 0;
6        int right = matrix[0].length;
7
8        List<Integer> result = new ArrayList<>();
9
10        while((top < bottom) && (left < right))
11        {
12            for(int i = left; i < right; i++)
13            {
14                result.add(matrix[top][i]);
15            }
16            top++;
17            if(top == bottom)
18            {
19                break;
20            }
21            for(int i = top; i < bottom; i++)
22            {
23                result.add(matrix[i][right-1]);
24            }
25            right--;
26            if(left == right)
27            {
28                break;
29            }
30            for(int i = right - 1; i >= left; i--)
31            {
32                result.add(matrix[bottom-1][i]);
33            }
34            bottom--;
35            for(int i = bottom - 1; i >= top; i--)
36            {
37                result.add(matrix[i][left]);
38            }
39            left++;
40        }
41        return result;
42    }
43}