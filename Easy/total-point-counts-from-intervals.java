/*
Problem: Total Point Counts From Intervals
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/total-point-counts-from-intervals/1
*/

class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n + 1];
        for (int[] in : intervals) {
            diff[in[0]] += in[2];          // start adding `count` at l
            diff[in[1] + 1] -= in[2];      // stop adding after r
        }
        int[] res = new int[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += diff[i];
            res[i] = running;
        }
        return res;
    }
}