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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head == null || head.next == null || k==1){
            return head;
        }

        // calculate length
        ListNode temp = head;
        int len = 0;

        while(temp != null){
            len++;
            temp = temp.next;
        }
        
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        temp = dummy;
        while(len >= k){
            ListNode start = temp.next;
            ListNode curr = start;
            ListNode prev = null;

            for(int i=0; i<k; i++){
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            temp.next = prev;
            start.next = curr;

            temp = start;
            len -= k;
        }
        return dummy.next;
    }
}