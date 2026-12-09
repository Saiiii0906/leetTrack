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
        ListNode dummy = new ListNode(0, head);
        ListNode prevGrp = dummy;

        while(true){
            ListNode kth = getk(prevGrp, k);
            if(kth == null) break;
            ListNode nextGrp = kth.next;

            ListNode prev = nextGrp;
            ListNode curr = prevGrp.next;
            while(curr != nextGrp){
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            ListNode oldFrist = prevGrp.next;
            prevGrp.next = kth;
            prevGrp = oldFrist;
        }

        return dummy.next;
    }

    private ListNode getk(ListNode node, int k){
        while(node != null && k>0){
            node = node.next;
            k--;
        }
        return node;
    }
}