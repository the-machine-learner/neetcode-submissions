class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<Character>();

        for(char value: s.toCharArray()){
            if(value == '(' || value == '{' || value == '['){
                stack.offerLast(value);
            }
            else{
                if(stack.isEmpty()) return false;
                switch(value){
                    case ')':
                        if(stack.peekLast() == '('){
                            stack.pollLast(); 
                        }else{
                            return false;
                        }
                        break;
                    case '}':
                        if(stack.peekLast() == '{'){
                            stack.pollLast();
                            
                        }else{
                            return false;
                        }
                        break;
                    case ']':
                        System.out.println( value);
                        if(stack.peekLast() == '['){
                            stack.pollLast();
                                                    System.out.println( value);
                        }else{
                            return false;
                        }
                        break;
                    default:
                        return false;                    
            }
        }
    }

    if(stack.isEmpty()) return true;
    return false; 
}

}
