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
        ListNode eh=new ListNode(-1);
        ListNode oh=new ListNode(-1);
        ListNode et=eh;
        ListNode ot=oh;
        ListNode curr=head;
        int count=1;
        while(curr!=null){
            if(count%2==0){
                et.next=curr;
                et=et.next;
            }
            else{
                ot.next=curr;
                ot=ot.next;
            }
            count++;
            curr=curr.next;
        }
        et.next=null;
        ot.next=eh.next;
        return oh.next;
    }
}
