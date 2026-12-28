/*
Problem: Detect Cycle In A Directed Graph
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1
*/

public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        int[] inDegree = new int[n];
        for(int u=0;u<n;u++) {
            for(int v: adj.get(u)) {
                inDegree[v]++;
            }
        }
        
        Queue<Integer> queue = new LinkedList<>();
        for(int i=0;i<n;i++) {
            if(inDegree[i] == 0) {
                queue.add(i);
            }
        }
        
        int count = 0;
        while(!queue.isEmpty()) {
            int u = queue.poll();
            count++;
            for(int v: adj.get(u)) {
                inDegree[v]--;
                if(inDegree[v] == 0) {
                    queue.add(v);
                }
            }
        }
        
        return count != n;
    }