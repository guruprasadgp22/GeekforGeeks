/*
Problem: Nth Node From End Of Linked List
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/nth-node-from-end-of-linked-list/1
*/

next = null;
    }
} */

class Solution {
    public int getKthFromLast(Node head, int k) {
        // code here
        int len = 0;
        Node curr= head;
        while(curr != null) {
            curr = curr.next;
            len++;
        }
        if(k > len) {
            return -1;
        }
        
        if(len == k) {
            return head.data;
        }
        
        curr = head;
        int j = len - k;
        
        while(j > 0) {
            curr = curr.next;
            j--;
        }
        
        return curr.data;