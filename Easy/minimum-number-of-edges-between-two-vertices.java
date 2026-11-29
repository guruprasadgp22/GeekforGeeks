/*
Problem: Minimum Number Of Edges Between Two Vertices
Difficulty: Easy
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/minimum-number-of-edges-between-two-vertices/1
*/

class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {
        int n = adj.size();
        if (u == v) return 0;

        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        dist[u] = 0;

        Queue<Integer> q = new LinkedList<>();
        q.add(u);

        while (!q.isEmpty()) {
            int node = q.poll();
            for (int next : adj.get(node)) {
                if (dist[next] == -1) {
                    dist[next] = dist[node] + 1;
                    if (next == v) return dist[next];
                    q.add(next);
                }
            }
        }
        return -1;
    }
}