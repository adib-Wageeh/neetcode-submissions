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
    public ListNode removeNthFromEnd(ListNode head, int n) {

        if(head == null) return null;

        ListNode temp = head;
        int length = 0;
        int index = 0;

        while(temp != null){
            temp = temp.next;
            length++;
        }
        temp = head;
        if( (n == 1 && length == 1) || length-n-1 == -1 ) return head.next;

        while(index != length-n-1){
            temp = temp.next;
            index += 1;
        }

        if(temp.next == null || temp.next.next == null){
            temp.next = null;
        }else {
            temp.next = temp.next.next;
        }

        return head;
    }
}
