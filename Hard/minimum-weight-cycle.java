/*
Problem: Minimum Weight Cycle
Difficulty: Hard
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/minimum-weight-cycle/1
*/

int[] temp = queue.poll();
                    int nextU = temp[1];
                    int weight = temp[0];
                    
                    if(weight != distance[nextU]) {
                        continue;
                    }
                    
                    for(ArrayList<Integer> next: adj.get(nextU)) {
                        int nextV = next.get(0);
                        int nextW = next.get(1);
                        
                        if((u == nextU && nextV == v && nextW == w) || (nextU == v && nextV == u && nextW == w)) {
                            continue;
                        }
                        
                        if(distance[nextV] > nextW + weight) {
                            distance[nextV] = nextW + weight;
                            queue.add(new int[]{distance[nextV], nextV});
                        }
                    }
                }
                
                if(distance[v] != Integer.MAX_VALUE) {
                    res = Math.min(res, distance[v] + w);
                }
            }
        }
        
        return res;
    }