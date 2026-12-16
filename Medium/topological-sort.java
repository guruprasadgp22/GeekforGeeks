/*
Problem: Topological Sort
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/topological-sort/1
*/

// code here
        int n = adj.size();
        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[n];
        
        for(int i=0;i<n;i++) {
            if(!visited[i]) {
                DFS(i, adj, visited, stack);
            }
        }
        
        ArrayList<Integer> res = new ArrayList<Integer>();
        while(!stack.isEmpty()) {
            res.add(stack.pop());
        }
        
        return res;
    }
    
    private void DFS(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Stack<Integer> stack) {
        visited[u] = true;
        for(int v: adj.get(u)) {
            if(!visited[v]){
                DFS(v, adj, visited, stack);
            }
        }
        
        stack.add(u);
    }
}