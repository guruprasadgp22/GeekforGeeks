/*
Problem: Possible Paths Between 2 Vertices 1587115620
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1
*/

int MOD = 1_000_000_007;
  public int countPaths(ArrayList<ArrayList<Integer>> adj, int u, int v) {
    int n = adj.size();
    boolean[] visited = new boolean[n];
    dp = new int[n];
    Arrays.fill(dp, -1);
    int count = DFS(u, v, adj, visited);
    return count;
  }

  private int DFS(int source, int target, ArrayList<ArrayList<Integer>> adj,
                  boolean[] visited) {
    if (source == target) {
      return 1;
    }

    if (dp[source] != -1) {
      return dp[source];
    }
    visited[source] = true;
    int res = 0;
    for (int x : adj.get(source)) {
      if (!visited[x]) {
        res = (res + DFS(x, target, adj, visited)) % MOD;
      }
    }

    visited[source] = false;
    return dp[source] = res;
  }
}