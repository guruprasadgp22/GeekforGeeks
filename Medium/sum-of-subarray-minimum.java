/*
Problem: Sum Of Subarray Minimum
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/sum-of-subarray-minimum/1
*/

left[i] = stack.isEmpty()? -1: stack.peek();
            }
            
            stack.add(i);
        }
        
        return left;
    }
    
    private int[] nextSmallerRight(int[] arr) {
        int[] right = new int[n];
        Stack<Integer> stack = new Stack<>();
        
        for(int i=n-1;i>=0;i--) {
            if(stack.isEmpty()) {
                right[i] = n;
            } else {
                while(!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                    stack.pop();
                }
                
                right[i] = stack.isEmpty()? n: stack.peek();
            }
            
            stack.add(i);
        }
        
        return right;
    }
}