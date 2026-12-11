/*
Problem: Merge K Sorted Linked Lists
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/merge-k-sorted-linked-lists/1
*/

if(start > end) {
            return null;
        }
        
        int mid = start + (end - start)/2;
        Node n1 = partitionMerge(start, mid, arr);
        Node n2 = partitionMerge(mid+1, end, arr);
        
        return merge(n1, n2);
    }
    
    private Node merge(Node n1, Node n2) {
        if(n1 == null) {
            return n2;
        }
        
        if(n2 == null) {
            return n1;
        }
        
        if(n1.data <= n2.data) {
            n1.next = merge(n1.next, n2);
            return n1;
        } else {
            n2.next = merge(n1, n2.next);
            return n2;
        }
    }
}