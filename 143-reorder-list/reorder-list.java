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
     static ListNode reverse(ListNode head){
        ListNode p=null;
        ListNode c=head;
        ListNode f= null;
        while(c!=null){
            f=c.next;
            c.next=p;
            p=c;
            c=f;
        }
        return p;
    }
    public ListNode reorderList(ListNode head) {
        ListNode slow =head;
        ListNode fast= head;
        while(fast.next!=null&&fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
       ListNode head2=slow.next;
        slow.next=null;
        head2=reverse(head2);
        
        ListNode temp1 = head;
        ListNode temp2 = head2;

        while(temp1 != null && temp2 != null){
            ListNode n1 = temp1.next;
            ListNode n2 = temp2.next;

            temp1.next = temp2;

            if(n1 == null)
                break;

            temp2.next = n1;

            temp1 = n1;
            temp2 = n2;
        }
         return head;
    }
}