/*
Problem: Sum Of Subarray Ranges  102202
Difficulty: Medium
Tags: N/A
URL: https://www.geeksforgeeks.org/problems/sum-of-subarray-ranges--102202/1
*/

} else {
                while(!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                    stack.pop();
                }
                res[i] = stack.isEmpty()? n: stack.peek();
            }
            stack.add(i);
        }
        
        return res;
    }
    
     private int[] ngr(int[] arr){
        int[] res = new int[n];
        Stack<Integer> stack = new Stack<>();
        
        for(int i=n-1;i>=0;i--) {
            if(stack.isEmpty()) {
                res[i] = n;
            } else {
                while(!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
                    stack.pop();
                }
                res[i] = stack.isEmpty()? n: stack.peek();
            }
            stack.add(i);
        }
        
        return res;
    }
}