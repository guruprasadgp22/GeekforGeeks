/*
Problem: Spirally Traversing A Matrix 1587115621
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/spirally-traversing-a-matrix-1587115621/1
*/

int up = 0;
        int down = mat.length-1;
        
        while(left <= right && up <= down) {
            for(int i=left;i<=right;i++) {
                res.add(mat[up][i]);
            }
            up++;
            
            for(int i=up;i<=down;i++) {
                res.add(mat[i][right]);
            }
            right--;
            
            if(up <= down) {
                for(int i=right;i>=left;i--) {
                    res.add(mat[down][i]);
                }
                down--;
            }
            
            if(left <= right) {
                for(int i=down;i>=up;i--) {
                    res.add(mat[i][left]);
                }
                left++;
            }
        }
        
        return res;