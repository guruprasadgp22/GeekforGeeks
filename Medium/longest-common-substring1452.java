/*
Problem: Longest Common Substring1452
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/longest-common-substring1452/1
*/

class Solution {
    public int longCommSubstr(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        int[] prev = new int[m + 1];           // prev[j] = common suffix length of s1[..i-1] and s2[..j-1]
        int best = 0;

        for (int i = 1; i <= n; i++) {
            int[] curr = new int[m + 1];
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    curr[j] = prev[j - 1] + 1;
                    best = Math.max(best, curr[j]);
                }
                // else curr[j] stays 0: a substring must be contiguous
            }
            prev = curr;
        }
        return best;
    }
}