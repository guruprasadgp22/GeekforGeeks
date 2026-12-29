/*
Problem: Minimum Subsets With Distinct Elements
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/minimum-subsets-with-distinct-elements/1
*/

class Solution {
    public int minSubsets(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int ele: arr) {
            map.put(ele, map.getOrDefault(ele, 0) + 1);
        }
        
        int max = 0;
        for(int ele: map.values()) {
            max = Math.max(ele, max);
        }
        return max;
    }
}