class Solution {
    public int largestRectangleArea(int[] heights) {
        
        //brute force
        // from each extend till min hight , their vertical height - O(n^2)

        // min change ... 
        // 2 - 1  ,  3 - 7 

        // here change happens 
        // 2 - 1  , 3 - 2 -> if min unchanged prev + 1 / + 2 - n^2 with stack


        // 2* > 1* but is 2 sustainaible, we can't stop keeping 1 ? 

        // empty the stack --- at this point calc happens 


        //stack
        
        Deque<Integer> stack = new ArrayDeque<>();
        Deque<Integer> stackHeight = new ArrayDeque<>();
        int hLen = heights.length;
        int ans = 0;
        // maintain index 
        for(int i = 0; i<hLen; i++){

        // ans = Math.max(ans, heights[i]);

            // if lower route it out and insert till current becomes higher or equal to higher
            int iForHeight = i;

            while(!stack.isEmpty() && stackHeight.peekLast() > heights[i]){
                //while routing calulate till curr - old -1 and change ans 
                int old = stack.pollLast();
                int oldHeight = stackHeight.pollLast();
                ans = Math.max((i - old)*oldHeight, ans);
                iForHeight = old; 

            }

            int lastInStack =  stack.isEmpty() ? -1 : stack.peekLast();
            

            if((stack.isEmpty()) || (!stack.isEmpty() && stackHeight.peekLast() < heights[i])){
                stack.offerLast(iForHeight);
                stackHeight.offerLast(heights[i]);
            }

        }

        //empty stack
        while(!stack.isEmpty()){
                //while routing calulate till curr - old -1 and change ans 
                int old = stack.pollLast();
                int oldHeight = stackHeight.pollLast();
                ans = Math.max((hLen - old)*oldHeight, ans);

        }

        return ans;


    }
}
