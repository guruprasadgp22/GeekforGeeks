/*
Problem: Number Of Subarrays With Maximum Values In Given Range5949
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/number-of-subarrays-with-maximum-values-in-given-range5949/1
*/

class Solution {
    int MOD = 1_000_000_007;
    public int countSubarrays(int[] arr, int l, int r) {
        return solve(arr, r) - solve(arr, l-1) ;        
    }
    
    private int solve(int[] arr, int x) {
        int i = 0;
        long res = -1;
        int n = arr.length;
        
        while(i < n) {
            int j = i;
            while(j < n && arr[j] <= x) {
                j++;
            }
            
            long len = j - i;
            long sum = (len * (len + 1))/2;
            res = res + sum;
            i = ++j;
        }
        
        return (int)res;
    }
}