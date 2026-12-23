/*
Problem: Lexicographically Largest Permutation
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/lexicographically-largest-permutation/1
*/

class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        ArrayDeque<Integer> dq = new ArrayDeque<>();
        for (int x : arr) {
            if (dq.isEmpty() || x >= dq.peekFirst()) dq.addFirst(x);   // new front is >= old front
            else dq.addLast(x);
        }
        return new ArrayList<>(dq);
    }
}