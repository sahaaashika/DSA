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
    public ListNode reverseList(ListNode head) {
        if(head==null || head.next==null) return head;
        ListNode curr= head.next, pre=head, nxt= head.next.next;
        while(curr!=null){
            pre.next=nxt;
            curr.next=head;
            head=curr;
            curr=nxt;
            if(nxt==null)   break;
            nxt=nxt.next;
        }
        return head;
    }
}