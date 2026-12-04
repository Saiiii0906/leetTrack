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
    public ListNode oddEvenList(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode odd = new ListNode(0);
        ListNode odd_pnt = odd;
        ListNode even = new ListNode(0);
        ListNode eve_pnt = even;

        int idx = 1;
        while(head != null){
            if(idx % 2==0){
                eve_pnt.next = head;
                eve_pnt = eve_pnt.next;
            }else{
                odd_pnt.next = head;
                odd_pnt = odd_pnt.next;
            }
            head = head.next;
            idx++;
        }

        eve_pnt.next = null;
        odd_pnt.next = even.next;
        return odd.next;

    }    
}