/*
Problem: Bipartite Graph
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/bipartite-graph/1
*/

int n = adj.size();
        int[] visited = new int[n];
        Arrays.fill(visited, -1);
        
        for(int i=0;i<n;i++) {
            if(visited[i] == -1) {
                if(!DFS(i, adj, visited, 0)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    private boolean DFS(int source, ArrayList<ArrayList<Integer>> adj, int[] visited, int currCol) {
        visited[source] = currCol;
        
        for(int x: adj.get(source)) {
            if(visited[x] == currCol) {
                return false;
            }
            
            if(visited[x] == -1) {
                if(!DFS(x, adj, visited, 1 - visited[source])) {
                    return false;
                }
            }
        }
        
        return true;
    }