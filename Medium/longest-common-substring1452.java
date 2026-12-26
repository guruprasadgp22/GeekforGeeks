/*
Problem: Longest Common Substring1452
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/longest-common-substring1452/1
*/

class Solution {
    public int longCommSubstr(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m+1][n+1];
        int best = 0;
        for(int i=m-1;i>=0;i--) {
            for(int j=n-1;j>=0;j--) {
                if(s1.charAt(i) == s2.charAt(j)) {
                    dp[i][j] = 1 + dp[i+1][j+1];
                }
                
                best = Math.max(dp[i][j], best);
            }
        }
        
        return best;
    }
}