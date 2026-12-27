/*
Problem: Chocolate Distribution Problem3825
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/chocolate-distribution-problem3825/1
*/

class Solution {
    public int findMinDiff(int arr[], int m) {
        // code here
        Arrays.sort(arr);
        int minDiff = Integer.MAX_VALUE;
        for(int i=0;i<arr.length-m+1;i++) {
            minDiff = Math.min(minDiff, Math.abs(arr[i] - arr[i+m-1]));
        }
        return minDiff;
    }
}