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
        ListNode prev = head;
        int size = 2;

        while(prev.next != null){
            int count=0;
            ListNode last = prev;
            while(count <size && last.next != null){
                last = last.next;
                count++;
            }

            if(count%2 == 1){
                prev = last;
            }else{
                ListNode tail = prev.next;
                ListNode curr = tail.next;
                for(int i=1; i<count; i++){
                    ListNode next = curr.next;
                    curr.next = prev.next;
                    prev.next = curr;
                    curr = next;
                }
                tail.next = curr;
                prev = tail;
            }

            size++;
        }
        return head;
    }
}