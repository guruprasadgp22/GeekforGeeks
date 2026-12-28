/*
Problem: Topological Sort
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/topological-sort/1
*/

// code here
        int n = adj.size();
        int[] inDegree = new int[n];
        for(int u=0;u<n;u++) {
            for(int v: adj.get(u)) {
                inDegree[v]++;
            }
        }
        
        Queue<Integer> queue = new LinkedList<>();
        for(int i=0;i<n;i++) {
            if(inDegree[i] == 0) {
                queue.add(i);
            }
        }
        
        ArrayList<Integer> res = new ArrayList<>();
        while(!queue.isEmpty()) {
            int u = queue.poll();
            res.add(u);
            
            for(int v: adj.get(u)) {
                inDegree[v]--;
                if(inDegree[v] == 0) {
                    queue.add(v);
                }
            }
        }
        
        return res;
    }