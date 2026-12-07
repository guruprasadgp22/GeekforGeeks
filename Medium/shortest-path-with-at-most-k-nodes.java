/*
Problem: Shortest Path With At Most K Nodes
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/shortest-path-with-at-most-k-nodes/1
*/

for(int[] x: distance) {
            Arrays.fill(x, Integer.MAX_VALUE);
        }
        
        PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> {
            return Integer.compare(a[1], b[1]);
        });
        
        queue.add(new int[]{src, 0, 0});
        distance[src][0] = 0;
        
        
        while(!queue.isEmpty()) {
            int[] temp = queue.poll();
            int u = temp[0];
            int weight = temp[1];
            int count = temp[2];
            
            if(weight > distance[u][count]) {
                continue;
            }
            
            if(u == dst) {
                return weight;
            }
            
            
            for(int[] v: adj.get(u)) {
                int nextU = v[0];
                int nextWeight = v[1];