/*
Problem: Ancestor Nodes In Dag
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/ancestor-nodes-in-dag/1
*/

ArrayList<TreeSet<Integer>> result = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      result.add(new TreeSet<>());
    }

    while (!stack.isEmpty()) {
      int u = stack.pop();

      for (int v : adj.get(u)) {
        result.get(v).add(u);
        result.get(v).addAll(result.get(u));
      }
    }

    ArrayList<ArrayList<Integer>> res = new ArrayList<>();
    for (TreeSet<Integer> set : result) {
      res.add(new ArrayList<>(set));
    }

    return res;
  }

  private void DFS(int source, ArrayList<ArrayList<Integer>> adj,
                   boolean[] visited, Stack<Integer> stack) {
    visited[source] = true;
    for (int v : adj.get(source)) {
      if (!visited[v]) {
        DFS(v, adj, visited, stack);
      }
    }