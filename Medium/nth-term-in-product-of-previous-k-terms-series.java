/*
Problem: Nth Term In Product Of Previous K Terms Series
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/nth-term-in-product-of-previous-k-terms-series/1
*/

class Solution {
    static final long MOD = 1_000_000_007L;

    private long power(long b, long e) {
        long r = 1; b %= MOD;
        while (e > 0) { if ((e & 1) == 1) r = r * b % MOD; b = b * b % MOD; e >>= 1; }
        return r;
    }

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        if (n < k) return (int) (arr[n] % MOD);
        long[] f = new long[n + 1];
        long window = 1;                                   // product of the last k terms
        for (int i = 0; i < k; i++) { f[i] = arr[i] % MOD; window = window * f[i] % MOD; }
        for (int i = k; i <= n; i++) {
            f[i] = window;                                 // F(i) = product of previous k terms
            // slide: add F(i), remove F(i-k)
            window = window * f[i] % MOD * power(f[i - k], MOD - 2) % MOD;
        }
        return (int) f[n];
    }
}