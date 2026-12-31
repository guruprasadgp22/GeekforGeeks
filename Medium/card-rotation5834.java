/*
Problem: Card Rotation5834
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/card-rotation5834/1
*/

class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];                         // Fenwick tree over slots 0..n-1, 1 = slot still free
        for (int i = 1; i <= n; i++) { bit[i] += 1; int j = i + (i & -i); if (j <= n) bit[j] += bit[i]; }
        int LOG = 1; while ((1 << LOG) <= n) LOG++;

        int[] res = new int[n];
        int cur = 0;                                        // rank (among free slots) of the card currently at the front
        for (int k = 1; k <= n; k++) {
            int m = n - k + 1;                              // cards still in the deck
            int target = (int) (((long) cur + k) % m);      // front advances by k around the circle
            int slot = kth(bit, n, LOG, target);            // slot of the card that ends up at the front: card k
            res[slot] = k;
            for (int i = slot + 1; i <= n; i += i & -i) bit[i]--;   // remove that slot
            cur = m > 1 ? target % (m - 1) : 0;             // next front is the slot right after the removed one
        }
        ArrayList<Integer> out = new ArrayList<>(n);
        for (int v : res) out.add(v);
        return out;
    }

    // 0-indexed position of the (k+1)-th free slot
    private int kth(int[] bit, int n, int LOG, int k) {
        int pos = 0, remaining = k + 1;
        for (int p = LOG; p >= 0; p--) {
            int next = pos + (1 << p);
            if (next <= n && bit[next] < remaining) { pos = next; remaining -= bit[next]; }