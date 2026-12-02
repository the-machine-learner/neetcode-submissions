class MinStack {
    
    private static final class Node {
        int val;
        Node prev;
        int minSoFar = Integer.MAX_VALUE;

        Node(int val, Node prev, int prevMin){
            this.val = val;
            this.prev = prev;
            this.minSoFar = Math.min(prevMin, val);
        }
    }

    Node head;

    public MinStack() {
        
    }
    
    public void push(int val) {
        
        Node newNode = new Node(val, head, head != null ? head.minSoFar : val);
        head = newNode;

    }
    
    public void pop() {
        if(head == null) throw new NoSuchElementException("no such element");
        head = head.prev;
    }
    
    public int top() {
        if(head == null) throw new NoSuchElementException("no such element");
        return head.val;
    }
    
    public int getMin() {
        if(head == null) throw new NoSuchElementException(" no such element");
        return head.minSoFar;
    }
}
