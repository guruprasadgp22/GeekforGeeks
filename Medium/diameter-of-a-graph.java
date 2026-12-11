/*
Problem: Diameter Of A Graph
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/diameter-of-a-graph/1
*/

private int[] BFS(int source, ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        Queue<Integer> queue = new LinkedList<>();
        int[] distance = new int[n];
        boolean[] visited = new boolean[n];
        queue.add(source);
        while(!queue.isEmpty()) {
            int u = queue.poll();
            visited[u] = true;
            for(int v: adj.get(u)) {
                if(!visited[v]) {
                    distance[v] = distance[u] + 1;
                    queue.add(v);
                }
            }
        }
        
        int maxDistance = 0;
        int node = source;
        
        for(int i=0;i<n;i++) {
            if(maxDistance < distance[i]) {
                maxDistance = distance[i];
                node = i;
            }
        }
        
        return new int[]{maxDistance, node};
    }
}