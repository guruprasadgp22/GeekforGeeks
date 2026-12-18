/*
Problem: Shortest Path In Weighted Undirected Graph
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/shortest-path-in-weighted-undirected-graph/1
*/

}
        }
        
        ArrayList<Integer> res = new ArrayList<>();
        if(distance[src] == Integer.MAX_VALUE) {
            res.add(-1);
            return res;
        }
        
        res.add(src);
        int u = src;
        
        while(u != dest) {
            int next = Integer.MAX_VALUE;
            
            for(ArrayList<Integer> ls: adj.get(u-1)) {
                int v = ls.get(0);
                int w = ls.get(1);
                
                if(distance[v] != Integer.MAX_VALUE && distance[u] == distance[v] + w) {
                    next = Math.min(v, next);
                }
            }
            
            u = next;
            res.add(u);
        }
        return res;
    }
}