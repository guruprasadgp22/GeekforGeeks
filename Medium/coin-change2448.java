/*
Problem: Coin Change2448
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/coin-change2448/1
*/

public int count(int coins[], int sum) {
        // code here.
        n = coins.length;
        dp = new int[n+1][sum+1];
        for(int[] x: dp) {
            Arrays.fill(x, -1);
        }
        return solve(0, sum, coins);
    }
    
    private int solve(int i, int sum, int[] coins) {
        if(sum == 0) {
            return 1;
        }
        
        if(i == n) {
            return 0;
        }
        
        if(dp[i][sum] != -1) {
            return dp[i][sum];
        }
        
        int take = 0;
        if(coins[i] <= sum) {
            take = solve(i, sum - coins[i], coins);
        }
        int skip = solve(i+1, sum, coins);
        
        return dp[i][sum] = skip + take;
    }