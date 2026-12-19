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
    public ListNode reverseEvenLengthGroups(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        
        ListNode temp = head;
        int len = 0;
        while(temp != null){
            len++;
            temp = temp.next;
        }
        
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        temp = dummy;

        int k=1;
        while(len > 0){
            int size = Math.min(k, len);

            if(size % 2 == 0){
                ListNode start = temp.next;
                ListNode prev = null;
                ListNode curr = start;

                for(int i=0; i< size; i++){
                    ListNode next = curr.next;
                    curr.next = prev;
                    prev = curr;
                    curr = next;
                }
                temp.next = prev;
                start.next = curr;

                temp = start;
            }
            else{
                for(int i=0; i<size; i++){
                    temp = temp.next;
                }
            }
            len -= size;
            k++;
        }
        return dummy.next;
    }
}