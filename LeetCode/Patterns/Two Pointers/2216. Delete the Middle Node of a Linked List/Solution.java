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
    public ListNode deleteMiddle(ListNode head) {
        ListNode temp=head;
        if(head.next == null)
        {
            return null;
        }
        int count=0;
        while(temp != null)
        {
            count++;
            temp=temp.next;
        }
        int middle=count/2;
        temp=head;
        for(int i=1;i<middle;i++)
        {
            temp=temp.next;
        }
        temp.next=temp.next.next;
        return head;
    }
}