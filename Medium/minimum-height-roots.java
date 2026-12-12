/*
Problem: Minimum Height Roots
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/minimum-height-roots/1
*/

class Solution {
  public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {
    // Code here
    int n = adj.size();
    ArrayList<Integer> res = new ArrayList<>();
    if (n == 1) {
      res.add(0);
      return res;
    }
    int[] inDegree = new int[n];
    for (int i = 0; i < n; i++) {
      for (int v : adj.get(i)) {
        inDegree[v]++;
      }
    }

    Queue<Integer> queue = new LinkedList<>();
    for (int i = 0; i < n; i++) {
      if (inDegree[i] == 1) {
        queue.add(i);
        inDegree[i]--;
      }
    }

    while (n > 2) {
      int size = queue.size();
      n -= size;

      while (size > 0) {
        int u = queue.poll();
        for (int v : adj.get(u)) {