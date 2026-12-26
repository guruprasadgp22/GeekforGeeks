/*
Problem: Lexicographically Largest Permutation
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/lexicographically-largest-permutation/1
*/

class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        // code here
        ArrayList<Integer> res = new ArrayList<>();
        res.add(arr[0]);
        for(int i=1;i<arr.length;i++) {
            if(res.getFirst() <= arr[i]) {
                res.addFirst(arr[i]);
            } else {
                res.addLast(arr[i]);
            }
        }
        
        return res;
    }
}