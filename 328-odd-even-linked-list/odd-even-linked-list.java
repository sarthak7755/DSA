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
        if(head==null||head.next==null)return head;
     ListNode d1=new ListNode(-1);
     ListNode d2= new ListNode(-1);
     ListNode t1=d1;
     ListNode t2= d2;
     ListNode temp=head;
     int idx=1;
      while(temp!=null){
          if(idx%2==0){
              t2.next=temp;
              t2=t2.next;
          }
          else{
              t1.next=temp;
              t1=t1.next;
          }
          temp=temp.next;
          idx++;
      }
      t1.next=d2.next;
      t2.next=null;
      return d1.next;
    
    }
}