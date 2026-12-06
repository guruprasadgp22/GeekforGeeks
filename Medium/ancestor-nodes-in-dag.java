/*
Problem: Ancestor Nodes In Dag
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/ancestor-nodes-in-dag/1
*/

}
        }
        
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        for(int i=0;i<n;i++) {
            res.add(new ArrayList<>());
        }
        
        for(int i=0;i<n;i++) {
            boolean[] visited = new boolean[n];
            DFS(i, revAdj, visited);
            
            for(int j=0;j<n;j++) {
                if(i!=j && visited[j]) {
                    res.get(i).add(j);
                }
            }
        }
        return res;
    }
    
    private void DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[u] = true;
        for(int v: adj.get(u)) {
            if(!visited[v]) {
                DFS(v, adj, visited);
            }
        }
    }
}