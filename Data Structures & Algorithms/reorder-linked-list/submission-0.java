/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    
    public ListNode revList(ListNode head){
        ListNode curr = head;
        ListNode prev = null;
        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
    
    public void reorderList(ListNode head) {
        //too small - 2
        if(head.next != null && head.next.next == null)return;

        //find partition and set next to null
        ListNode partition = head;
        int cnt = 1;
        ListNode ptr = head;
        while(ptr!=null){
            ptr = ptr.next;
            cnt++;
        }
        ptr = head;
        for(int i = 1; i<cnt/2; i++){
            ptr = ptr.next;
        }
        ListNode postPartition = ptr.next;
        ptr.next = null;
        
        //reverse the post partition list
        postPartition = revList(postPartition);

        ptr = postPartition;
        while(ptr!=null){
            System.out.print(ptr.val);
            ptr = ptr.next;
        }
        System.out.println(" ");
        ptr = head;
        while(ptr!=null){
            System.out.print(ptr.val);
            ptr = ptr.next;
        }

        //intermingle start from 1st 
        ListNode newHead = new ListNode(0);
        ptr = newHead;
        

        while(partition != null || postPartition != null ){
            // ListNode next = partition.next;
            // partition.next = postPartition;
            // partition = partition.next;
            // partition.next = 
            // partition = next;
            // postPartition = postPartition.next;
            if(partition != null){
                ptr.next = partition;
                partition = partition.next;
                ptr = ptr.next;
            }
            if(postPartition != null){
                ptr.next = postPartition;
                postPartition = postPartition.next;
                ptr = ptr.next;
            }

        }
        ptr = newHead;
        while(ptr!=null){
            System.out.print(ptr.val);
            ptr = ptr.next;
        }
        newHead = newHead.next;
        return;
    }
}
