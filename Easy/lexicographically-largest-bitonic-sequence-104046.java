/*
Problem: Lexicographically Largest Bitonic Sequence  104046
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/lexicographically-largest-bitonic-sequence--104046/1
*/

class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        // code here
        List<Integer> res = new ArrayList<>();
        int i = r;
        while(i >= l && res.size() < n-1) {
            res.addLast(i);
            i--;
        }
        i = r - 1;
        while(i >=l && res.size() < n) {
            res.addFirst(i);
            i--;
        }
        
        if(res.size() < n) {
            return new int[]{-1};
        } else {
            int[] arr = new int[n];
            i = 0;
            for(int ele: res) {
                arr[i++] = ele;
            }
            
            return arr;
        }
    }
}