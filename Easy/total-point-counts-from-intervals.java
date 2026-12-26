/*
Problem: Total Point Counts From Intervals
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/total-point-counts-from-intervals/1
*/

class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] arr = new int[n];
        for(int[] x: intervals) {
            int left = x[0];
            int right = x[1];
            int val = x[2];
            arr[left] += val;
            if(right+1 < n) {
                arr[right+1] += -val;
            }
        }
        
        for(int i=1;i<n;i++) {
            arr[i] += arr[i-1];
        }
        
        return arr;
    }
}