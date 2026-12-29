// Last updated: 12/29/2026, 9:43:44 PM
1
2class Solution {
3    public void rotate(int[] nums, int k) {
4
5        int n = nums.length;
6        k = k % n;
7        reverse(nums, 0, n - 1);
8        reverse(nums, 0, k - 1);
9        reverse(nums, k, n - 1);
10    }
11
12    public void reverse(int[] nums, int left, int right) {
13
14        while (left < right) {
15
16            int temp = nums[left];
17            nums[left] = nums[right];
18            nums[right] = temp;
19
20            left++;
21            right--;
22        }
23    }
24}