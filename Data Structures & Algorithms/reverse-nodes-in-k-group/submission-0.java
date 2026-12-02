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

    private ListNode reverse(ListNode head, int limit){
        ListNode prev = null;
        ListNode curr  = head;
        for(int i = 1; i<=limit; i++){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next; 
        }

        return prev;
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        
        ListNode ptr = head;
        ListNode tempHead = head;
        ListNode ansHead = null;
        int cnt = 0;
        ListNode lastTail= null;
        while(ptr != null){
            cnt++; 
            if(cnt == k){
                if(ansHead == null){
                    ansHead = ptr;
                }
                ptr = ptr.next;
                ListNode newHead = reverse(tempHead,k);
                tempHead.next = ptr;
                if(lastTail != null)lastTail.next = newHead;
                lastTail = tempHead;
                tempHead = ptr;  
                cnt = 0;
            }else{
                ptr = ptr.next;
            }

        }

        return ansHead;

    }
}
