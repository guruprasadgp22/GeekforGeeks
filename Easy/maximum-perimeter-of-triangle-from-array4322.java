/*
Problem: Maximum Perimeter Of Triangle From Array4322
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/maximum-perimeter-of-triangle-from-array4322/1
*/

class Solution {
    public int maxPerimeter(int[] arr) {
        Arrays.sort(arr);
        int i = arr.length-1;
        while(i >= 2) {
            if(arr[i-2] + arr[i-1] > arr[i]) {
                return arr[i-2] + arr[i-1] + arr[i];
            }
            i--;
        }
        return -1;
    }
}