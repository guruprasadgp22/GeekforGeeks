/*
Problem: Minimum Spanning Tree
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/minimum-spanning-tree/1
*/

});
        
        boolean[] visited = new boolean[n];
        int sum = 0;
        queue.add(new int[] {0, 0});
        
        while(!queue.isEmpty()) {
            int[] temp = queue.poll();
            int u = temp[1];
            int w = temp[0];
            
            if(visited[u]) {
                continue;
            }
            
            visited[u] = true;
            sum += w;
            
            for(ArrayList<Integer> nextU: adj.get(u)) {
                int nextV = nextU.get(0);
                int nextW = nextU.get(1);
                
                if(!visited[nextV]) {
                    queue.add(new int[]{nextW, nextV});
                }
            }
        }
        return sum;
    }
}