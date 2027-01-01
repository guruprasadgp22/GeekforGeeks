/*
Problem: Split Into Subsequences
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/split-into-subsequences/1
*/

int index = binarySearch(list, ele);
            
            if(index == -1) {
                list.add(ele);
            } else {
                list.set(index, ele);
            }
        }
        
        return list.size();
    }
    
    private int binarySearch(Vector<Integer> nums, int key) {
        int low = 0;
        int high = nums.size()-1;
        int res = -1;
        
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(nums.get(mid) > key) {
                res = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }