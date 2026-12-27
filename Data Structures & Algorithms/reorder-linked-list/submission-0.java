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
    public void reorderList(ListNode head) {

        if(head == null) return;
        List<ListNode> nodes = new ArrayList<>(){};
        boolean forward = true;

        ListNode temp = head;
        while(temp != null){
            nodes.add(temp);
            temp = temp.next;
        }
        int l=0,r=nodes.size()-1;

        while (l < r){
            if(forward) {
                nodes.get(l).next = nodes.get(r);
                l++;
            }else{
                nodes.get(r).next = nodes.get(l);
                r--;
            }
            forward = !forward;
        }
        nodes.get(l).next = null;
    }
}
