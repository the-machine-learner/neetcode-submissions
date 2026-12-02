class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<Integer> ();
        for(String token: tokens){
            int i1;
            int i2;
            switch (token) {
                case "+":
                    i1 = stack.pollLast();
                    i2 = stack.pollLast();
                    stack.offerLast(i2+i1);
                    break;
                case "-":
                    i1 = stack.pollLast();
                    i2 = stack.pollLast();
                    stack.offerLast(i2-i1);
                    break;
                case "*":
                    i1 = stack.pollLast();
                    i2 = stack.pollLast();
                    stack.offerLast(i2*i1);
                    break;
                case "/":
                    i1 = stack.pollLast();
                    i2 = stack.pollLast();
                    stack.offerLast(i2/i1);
                    break;
                default:
                    int tokenInt = Integer.parseInt(token);
                    stack.offerLast(tokenInt);
            }          
        }
        return stack.pollLast();
    }
}
