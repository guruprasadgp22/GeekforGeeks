/*
Problem: Print Matrix In Diagonal Pattern
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/print-matrix-in-diagonal-pattern/1
*/

class Solution {
  public List<Integer> matrixDiagonally(int[][] mat) {
    // code here
    int m = mat.length;
    int n = mat[0].length;
    HashMap<Integer, List<Integer>> map = new HashMap<>();
    for (int i = 0; i < m; i++) {
      for (int j = 0; j < n; j++) {
        int key = i + j;
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(mat[i][j]);
      }
    }
    
    List<Integer> res = new ArrayList<>();
    for(Map.Entry<Integer, List<Integer>> entry: map.entrySet()) {
        int key = entry.getKey();
        List<Integer> ls = entry.getValue();
        if(key % 2 == 0) {
            Collections.reverse(ls);
        }
        
        for(int ele: ls) {
            res.add(ele);
        }
    }
    
    return res;
  }
}