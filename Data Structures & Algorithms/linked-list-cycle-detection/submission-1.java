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
    public boolean hasCycle(ListNode head) {
        ListNode ptr1 = head;
        ListNode ptr2 = head;

        if(ptr1 == null)return false;

        while(ptr1 != null && ptr2 != null && ptr2.next != null){
            ptr1  = ptr1.next;
            ptr2 = ptr2.next.next;

            if(ptr1 == ptr2) return true;
        }

        return false;
    }
}
