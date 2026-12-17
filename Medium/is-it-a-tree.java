/*
Problem: Is It A Tree
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/is-it-a-tree/1
*/

}
        
        boolean[] visited = new boolean[V];
        for(int i=0;i<V;i++) {
            if(!visited[i]) {
                if(DFS(i, adj, visited, -1)) {
                    return false;
                }
            }
        }
        return edgeCount == V - 1;
    }
    
    private boolean DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, int parent) {
        visited[u] = true;
        
        for(int v: adj.get(u)) {
            if(!visited[v]) {
                edgeCount++;
                if(DFS(v, adj, visited, u)) {
                    return true;
                }
            } else if(v != parent) {
                return true;
            }
        }
        
        return false;
    }
}