/*
Problem: Strongly Connected Components Kosarajus Algo
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/1
*/

}
        }

        // Pass 2: DFS on the reversed graph in decreasing finish time; each DFS = one SCC
        visited = new boolean[n];
        int count = 0;

        for (int i = n - 1; i >= 0; i--) {
            int s = order[i];
            if (visited[s]) continue;

            count++;
            int top = 0;
            stack[top++] = s;
            visited[s] = true;

            while (top > 0) {
                int u = stack[--top];
                for (int v : rev.get(u)) {
                    if (!visited[v]) {
                        visited[v] = true;
                        stack[top++] = v;
                    }
                }
            }
        }

        return count;
    }
}