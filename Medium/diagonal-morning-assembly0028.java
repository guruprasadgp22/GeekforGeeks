/*
Problem: Diagonal Morning Assembly0028
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/diagonal-morning-assembly0028/1?page=22&company=Microsoft&sortBy=submissions
*/

}
        }
        
        for(Map.Entry<Integer, List<Integer>> entry: map.entrySet()) {
            int key = entry.getKey();
            List<Integer> ls = entry.getValue();
            
            if(key == 0) {
                continue;
            } else if(key < 0) {
                ls.sort((a, b) -> {
                    return Integer.compare(a, b);
                });
            } else {
                ls.sort(Collections.reverseOrder());
            }
        }
        
        for(int i=0;i<m;i++) {
            for(int j=0;j<n;j++) {
                int key = i - j;
                if(key == 0) {
                    mat[i][j] = map.get(key).removeFirst();
                    continue;
                }
                
                mat[i][j] = map.get(key).removeLast();
            }
        }
    }
}