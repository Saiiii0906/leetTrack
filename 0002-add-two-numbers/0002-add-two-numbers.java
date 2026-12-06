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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dup = new ListNode();
        ListNode res = dup;
        int total = 0, caryy =0;

        while(l1 != null || l2 != null || caryy !=0){
            total = caryy;

            if(l1 != null){
                total += l1.val;
                l1 = l1.next;
            }

            if(l2!=null){
                total += l2.val;
                l2 = l2.next;

            }


            int num = total % 10;
            caryy = total / 10;
            dup.next = new ListNode(num);
            dup = dup.next;
        }

        return res.next;
    }
}