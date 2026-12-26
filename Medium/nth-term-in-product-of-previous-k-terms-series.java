/*
Problem: Nth Term In Product Of Previous K Terms Series
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/nth-term-in-product-of-previous-k-terms-series/1
*/

dq.addLast((long)ele);
            n--;
            if(n == 0) {
                return (int)product;
            }
        }
        dq.addLast(product);
        
        while(n > 0) {
            long first = dq.pollFirst();
            product = product * power(first, MOD -2) % MOD;
            product = product * dq.peekLast() % MOD;
            dq.addLast(product);
            n--;
        }
        return dq.peekLast().intValue();
    }
    
    private long power(long a, long b) {
        long r = 1;
        a %= MOD;
        
        while(b > 0) {
            if((b & 1) == 1) {
                r = r * a % MOD;
            }
            
            a = a * a % MOD;
            b >>= 1;
        }