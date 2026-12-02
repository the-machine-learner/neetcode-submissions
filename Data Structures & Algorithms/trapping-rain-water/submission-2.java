class Solution {
    public int trap(int[] height) {
        // int prevHigh = 0;

        Deque<Integer> stack = new ArrayDeque<Integer>();

        int ans = 0;
        for(int i = 0; i<height.length; i++){
            while(!stack.isEmpty()  && height[stack.peek()] <= height[i]){
                int base = height[stack.pop()];
                int prevHigh = !stack.isEmpty() ? stack.peek() : -1;
                int width = i - prevHigh -1;
                if(prevHigh != -1){
                    ans += (Math.min(height[prevHigh], height[i]) - base)*width;
                }
                    
            }
            stack.push(i);
            // System.out.println(stack);
        }
        return ans;
    }
}
