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
    public int pairSum(ListNode head) {
        Stack<Integer> half = new Stack<>();
        ListNode sl = head;
        ListNode ft = head;

        while(ft != null && ft.next != null){
            half.push(sl.val);
            sl = sl.next;
            ft = ft.next.next;
        }

        int res = 0;
        while(sl != null){
            res = Math.max(res, half.pop() + sl.val);
            sl = sl.next;
        }

        return res;
    }
}