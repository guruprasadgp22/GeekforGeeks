/*
Problem: Minimize The Heights3351
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/minimize-the-heights3351/1
*/

class Solution {
    public int getMinDiff(int[] arr, int k) {
        // code here
        Arrays.sort(arr);
        int min = arr[0];
        int max = arr[arr.length-1];
        
        int res = max - min;
        for(int i=1;i<arr.length;i++) {
            if(arr[i] - k < 0) {
                continue;
            }
            
            int minEle = Math.min(min + k, arr[i] - k);
            int maxEle = Math.max(arr[i-1] + k, max - k);
            res = Math.min(maxEle - minEle, res);
        }
        
        return res;
    }
}