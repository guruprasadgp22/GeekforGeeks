/*
Problem: Kill Captain America0228
Difficulty: Hard
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/kill-captain-america0228/1
*/

// code here
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();
        for(int i=0;i<=n;i++) {
            adj.add(new ArrayList<>());
            revAdj.add(new ArrayList<>());
        }
        
        for(int[] x: gates) {
            int u = x[0];
            int v = x[1];
            adj.get(u).add(v);
            revAdj.get(v).add(u);
        }
        int u = -1;
        boolean[] visited = new boolean[n+1];
        for(int i=1;i<=n;i++) {
            if(!visited[i]) {
                DFS(i, revAdj, visited);
                u = i;
            }
        }
        
        Arrays.fill(visited, false);
        if(DFS(u, revAdj, visited) != n) {
            return 0;
        }
        Arrays.fill(visited, false);
        return DFS(u, adj, visited);
    }