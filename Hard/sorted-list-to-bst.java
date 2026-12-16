/*
Problem: Sorted List To Bst
Difficulty: Hard
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/sorted-list-to-bst/1
*/

}

}*/

class Solution {
    public TNode sortedListToBST(LNode head) {
        // code here
        if(head == null) {
            return null;
        }
        
        if(head.next == null) {
            return new TNode(head.data);
        }
        
        LNode slow = head;
        LNode fast = head;
        LNode slow_prev = null;
        
        while(fast != null && fast.next != null) {
            slow_prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        
        TNode root = new TNode(slow.data);
        slow_prev.next = null;
        root.left = sortedListToBST(head);
        root.right = sortedListToBST(slow.next);
        return root;
    }