/*
Problem: Rearrange Linked List In Place
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/rearrange-linked-list-in-place/1
*/

}
}*/

class Solution {
    Node curr;
    public Node inPlace(Node root) {
        curr = root;
        solve(root);
        return root;
    }
    
    private void solve(Node root) {
        if(root == null) {
            return;
        }
        
        solve(root.next);
        Node temp = curr.next;
        if(curr.next == null) {
            return;
        }
        curr.next = root;
        if(root == curr) {
            curr.next = null;
            return;
        }
        root.next = (temp == root)? null: temp;
        curr = temp;
    }
}