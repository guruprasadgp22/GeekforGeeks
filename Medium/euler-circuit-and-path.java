/*
Problem: Euler Circuit And Path
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/euler-circuit-and-path/1
*/

}
        
        boolean[] visited = new boolean[n];
        DFS(start, adj, visited);
        
        for(int i=0;i<n;i++) {
            if(adj.get(i).size() > 0 && !visited[i]) {
                return 0;
            }
        }
        
        if(oddDegree == 0) {
            return 2;
        }
        
        if(oddDegree == 2 ) {
            return 1;
        }
        
        return 0;
    }
    
    private void DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[u] = true;
        
        for(int v: adj.get(u)) {
            if(!visited[v]) {
                DFS(v, adj, visited);
            }
        }
    }