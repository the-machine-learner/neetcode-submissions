class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        int tLen = temperatures.length;
        //stack
        Deque<Integer> stack = new ArrayDeque<>();
        int [] ans = new int [tLen];

        
        for (int i = 0; i < tLen; i++ ){
            //pop and put popped idx = curr - popped in ans arr
            while(!stack.isEmpty() && temperatures[stack.peekLast()] < temperatures[i])
                ans[stack.peekLast()] = i - stack.pollLast();

            //insert current in stack
            stack.offerLast(i);
        }
        
        while(!stack.isEmpty()){
            int lastElt = stack.pollLast();
            ans[lastElt] = 0;
        }

        return ans;


    }
}
