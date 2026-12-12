/*
Problem: Maximum Depth Of Binary Tree
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/maximum-depth-of-binary-tree/1
*/

/*  Binary Tree Node Structure
class Node
{
    int data;
    Node left, right;

    Node(int item)
    {
        data = item;
        left = right = null;
    }
}
*/
class Solution {
    public static int maxLevel(Node root) {
        // code here
        if(root == null) {
            return 0;
        }
        
        int left = 1 + maxLevel(root.left);
        int right = 1 + maxLevel(root.right);
        return Math.max(left, right);
    }
}