/*
Problem: Sum Of Subarray Ranges  102202
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/sum-of-subarray-ranges--102202/1
*/

class Solution {
    int n;
    public int subarrayRanges(int[] arr) {
        n = arr.length;
        int[] NSL = nextSmallestElementLeft(arr);
        int[] NSR = nextSmallestElementRight(arr);
        int[] NGL = nextGreatestElementLeft(arr);
        int[] NGR = nextGreatestElementRight(arr);
        long totalMin = 0;
        long totalMax = 0;
        
        for(int i=0;i<n;i++) {
            long leftMin = i - NSL[i];
            long rightMin = NSR[i] - i;
            long leftMax = i - NGL[i];
            long rightMax = NGR[i] - i;
            totalMin += leftMin * rightMin * arr[i];
            totalMax += leftMax * rightMax * arr[i];
        }
        
        return (int)(totalMax - totalMin);
    }
    
    private int[] nextSmallestElementLeft(int[] arr) {
        int[] left = new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<n;i++) {
            if(stack.isEmpty()) {
                left[i] = -1;
            } else {
                while(!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {