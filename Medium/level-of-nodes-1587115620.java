/*
Problem: Level Of Nodes 1587115620
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/level-of-nodes-1587115620/1
*/

class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        // code here
        int n = adj.size();
        boolean[] visited = new boolean[n];
        
        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);
        visited[0] = true;
        
        int level = 0;
        
        while(!queue.isEmpty()) {
            int size = queue.size();
            
            while(size > 0) {
                int u = queue.poll();
                
                if(u == x) {
                    return level;
                }
                
                for(int v: adj.get(u)) {
                    if(!visited[v]) {
                        visited[v] = true;
                        queue.add(v);
                    }
                }
                size--;
            }
            level++;