/*
Problem: Shortest Cycle
Difficulty: Hard
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/shortest-cycle/1
*/

public int shortCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        int res = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            Queue<Integer> queue = new LinkedList<>();
            int[] distance = new int[n];
            Arrays.fill(distance, -1);
            int[] parent = new int[n];
            Arrays.fill(parent, -1);
            queue.add(i);
            distance[i] = 0;

            while (!queue.isEmpty()) {
                int u = queue.poll();
                for (int v : adj.get(u)) {
                    if (distance[v] == -1) {
                        distance[v] = distance[u] + 1;
                        parent[v] = u;
                        queue.add(v);
                    } else if (v != parent[u]) {
                        int len = distance[u] + distance[v] + 1;
                        res = Math.min(res, len);
                    }
                }
            }
        }

        return res == Integer.MAX_VALUE ? -1 : res;
    }
}