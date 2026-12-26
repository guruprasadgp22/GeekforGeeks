/*
Problem: Longest Equal Subarray With At Most K Increments
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/longest-equal-subarray-with-at-most-k-increments/1
*/

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        
        Deque<Integer> dq = new ArrayDeque<>();
        int left = 0;
        int res = 0;
        long currentSum = 0;
        
        for(int right = 0; right < n; right++) {
            currentSum += arr[right];
            
            while(!dq.isEmpty() && arr[right] > arr[dq.peekLast()]) {
                dq.pollLast();
            }
            dq.addLast(right);
            
            while(true) {
                long actualSum = (long)arr[dq.peekFirst()] * (right - left +1);
                if(actualSum - currentSum <= k) {
                    break;
                }
                
                currentSum -= arr[left];
                if(dq.peekFirst() == left) {
                    dq.pollFirst();
                }
                left++;
            }
            
            res = Math.max(res, right - left + 1);