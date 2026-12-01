/*
Problem: Detect Cycle In An Undirected Graph
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1
*/

int n = adj.size();
        boolean[] visited = new boolean[n];
        
        for(int i=0;i<n;i++) {
            if(!visited[i]) {
                if(DFS(i, -1, adj, visited)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    private boolean DFS(int source, int parent, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[source] = true;
        
        for(int x: adj.get(source)) {
            if(!visited[x]) {
                if(DFS(x, source, adj, visited)) {
                    return true;
                }
            } else if(parent != x) {
                return true;
            }
        }
        
        return false;
    }
}