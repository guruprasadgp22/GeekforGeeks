/*
Problem: Decimal Equivalent Of Binary Linked List
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/decimal-equivalent-of-binary-linked-list/1
*/

/* LinkedList Node structure
class Node {
    int data;   // data is either 0 or 1
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
};
*/
class Solution {
    public int decimalValue(Node head) {
        int total = 0;
        int MOD = 1_000_000_007;
        while(head != null) {
            total = (total * 2 % MOD + head.data)%MOD;
            head = head.next;
        }
        return total;
    }
};