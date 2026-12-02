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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode ptr1 = list1;
        ListNode ptr2 = list2;
        ListNode itr = new ListNode(0);
        ListNode head = itr;
        // find head
        int val1 = Integer.MAX_VALUE;
        int val2 = Integer.MAX_VALUE;

        // if(ptr1!=null) val1 = ptr1.val;
        // if(ptr2!=null) val2 = ptr2.val;

        // if(val1 < val2) head = ptr1;
        // else head = ptr2;

        while(ptr1 != null && ptr2 != null){
            if(ptr1.val < ptr2.val){
                itr.next = ptr1;
                ptr1 = ptr1.next;
            }else{
                itr.next = ptr2;
                ptr2 = ptr2.next;
            }
            // System.out.println(head.val); 
            itr = itr.next;
        }

        if(ptr1!=null)
            itr.next = ptr1;
        else
            itr.next = ptr2;

        return head.next;
    }
}