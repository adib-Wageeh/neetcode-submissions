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
    public ListNode reverseList(ListNode head) {
        if(head == null) return null;

        ListNode temp = head.next;
        ListNode temp2;
        head.next = null;
        ListNode prev = head;

        while(temp != null){
            temp2 = temp;
            temp = temp.next;
            temp2.next = prev;
            prev = temp2;
        }
        return prev;
    }
}
