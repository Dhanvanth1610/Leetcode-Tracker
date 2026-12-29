// Last updated: 12/29/2026, 9:42:58 PM
1class Solution {
2    boolean solve(int[] nums,int i,long p1,long p2,long target){
3        if(i == nums.length) return p1 == target && p2 == target;
4        //add the current element to set1
5        boolean a = solve(nums,i+1,p1*nums[i],p2,target);
6        //add the current element to set 2
7        boolean b = solve(nums,i+1,p1,p2*nums[i],target);
8        return a | b;
9    }
10    public boolean checkEqualPartitions(int[] nums, long target) {
11        return solve(nums,0,1,1,target);
12    }
13}