/*
Problem: Longest Equal Subarray With At Most K Increments
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/longest-equal-subarray-with-at-most-k-increments/1
*/

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length, best = 0, l = 0;
        long sum = 0;
        ArrayDeque<Integer> mx = new ArrayDeque<>();            // indices, values decreasing -> front is window max
        for (int r = 0; r < n; r++) {
            sum += arr[r];
            while (!mx.isEmpty() && arr[mx.peekLast()] <= arr[r]) mx.pollLast();
            mx.addLast(r);
            while ((long) arr[mx.peekFirst()] * (r - l + 1) - sum > k) {   // cost to raise all to the max
                sum -= arr[l];
                if (mx.peekFirst() == l) mx.pollFirst();
                l++;
            }
            best = Math.max(best, r - l + 1);
        }
        return best;
    }
}