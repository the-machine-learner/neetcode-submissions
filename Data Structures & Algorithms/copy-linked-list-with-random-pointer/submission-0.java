/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        //deep copy 
        //NodeOld -> NodeNew mapping 

        HashMap<Node, Node> map = new HashMap<>();

        Node ptr = head;
        Node head2 = new Node(0);
        Node ptr2 = head2;
        while(ptr != null){
            Node newNode = new Node(ptr.val);
            map.put(ptr,newNode);
            ptr2.next = newNode;
            ptr = ptr.next;
            ptr2 = ptr2.next; 
        }
        head2 = head2.next;

        ptr2 = head2;
        ptr = head;
        while(ptr2 != null && ptr!= null){
            if(ptr.random != null)
                ptr2.random = map.get(ptr.random);
            ptr2 = ptr2.next;
            ptr = ptr.next;
        }

        return head2;

    }
}
