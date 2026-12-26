/*
Problem: Minimum Deques To Sort An Array
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/minimum-deques-to-sort-an-array/1
*/

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[][] nums = new int[n][2];
        for(int i=0;i<n;i++) {
            nums[i][0] = arr[i];
            nums[i][1] = i;
        }
        
        Arrays.sort(nums, (a, b) -> {
            return Integer.compare(a[0], b[0]);
        });
        
        boolean valid = false;
        int count = 1;
        for(int i=1;i<n;i++) {
            if(nums[i][1] > nums[i-1][1]) {
                valid = true;
            } else if(valid) {
                count++;
                valid = false;
            }
        }
        
        return count;
    }
};