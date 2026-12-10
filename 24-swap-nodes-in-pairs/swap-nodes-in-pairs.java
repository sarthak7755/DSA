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
    public ListNode swapPairs(ListNode head) {

        if(head == null || head.next == null)
            return head;

        ListNode d1 = new ListNode(-1);
        ListNode t1 = d1;

        ListNode d2 = new ListNode(-1);
        ListNode t2 = d2;

        ListNode temp = head;
        int idx = 1;

        while(temp != null){
            if(idx % 2 == 0){
                t2.next = temp;
                t2 = t2.next;
            }
            else{
                t1.next = temp;
                t1 = t1.next;
            }

            temp = temp.next;
            idx++;
        }

        t1.next = null;
        t2.next = null;

        ListNode p1 = d1.next;
        ListNode p2 = d2.next; 

        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        while(p1 != null && p2 != null){

            tail.next = p2;
            tail = tail.next;
            p2 = p2.next;

            tail.next = p1;
            tail = tail.next;
            p1 = p1.next;
        }

        if(p1 != null)
            tail.next = p1;

        return dummy.next;
    }
}