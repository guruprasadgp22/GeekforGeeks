/*
Problem: Detect Cycle In An Undirected Graph
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1
*/

public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        Queue<int[]> queue = new LinkedList<>();
        
        for(int i=0;i<n;i++) {
            if(!visited[i]) {
                queue.add(new int[]{i, -1});
                visited[i] = true;
                
                while(!queue.isEmpty()) {
                    int[] temp = queue.poll();
                    int u = temp[0];
                    int parentU = temp[1];
                    
                    for(int v: adj.get(u)) {
                        if(!visited[v]) {
                            visited[v] = true;
                            queue.add(new int[]{v, u});
                        } else if(parentU != v) {
                            return true;
                        }
                    }
                }
            }
        }
        
        return false;
    }
}