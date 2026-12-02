class LRUCache {

    private int capacity;
    private int size;
    private HashMap<Integer,Node> map;
    private Node head;
    private Node last;
    //Node

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        map = new HashMap<>();
    }

    private static class Node {
        int value;
        int key;
        Node next;
        Node prev;
        Node(int val, int key){
            this.value = val;
            this.key = key;
        }
    }
    
    //add last
    private void add(int key, int val){  
        Node newNode = new Node(val, key);
        if(this.last != null){
            this.last.next = newNode;
            newNode.prev = last;
        }
        this.last = newNode;

        if(head == null){
            this.head = newNode;
        }
        this.size++;
        this.map.put(key, newNode);
    }

    //remove first
    private void remove(int key){
        //node not present return
        if(!this.map.containsKey(key))return;
        
        //Node node
        Node node = this.map.get(key);
        Node prevNode = node.prev;
        Node nextNode = node.next;  
        if(prevNode != null){
            prevNode.next = nextNode;
        }else{
            this.head = nextNode;
        }

        if(nextNode != null){
            nextNode.prev = prevNode;
        }else{
            this.last = prevNode;
        }

        this.size--;
        this.map.remove(key);
        return;

    }

    public int get(int key) {
        //node = map.get . value
        Node ans = this.map.getOrDefault(key, null);
        if(ans != null){ 
            //remove node
            this.remove(key);
            //add node
            this.add(key, ans.value);

            return ans.value;
        }
        return -1;

    }
    
    public void put(int key, int value) {
        
        //remove always needed as put modifies LRU order    
        this.remove(key);
    
        //remove node if size hitting capcaity
        if(this.size == this.capacity){
            this.remove(this.head.key);
        }
        
        // add the key
        this.add(key,value);
    }
}
