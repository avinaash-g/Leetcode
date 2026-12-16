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
class Solution 
{
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) 
    {
        ListNode dummy=new ListNode(0);
        ListNode curr=dummy;
        ListNode l=l1,r=l2;
        int carry=0;
        while(l!=null || r!=null || carry!=0)
        {
            int sum=carry;
            if(l!=null){sum+=l.val;}
            if(r!=null){sum+=r.val;}
            int digit=sum%10;
            carry=sum/10;

            curr.next=new ListNode(digit);
            curr=curr.next;

            if(l!=null){l=l.next;}
            if(r!=null){r=r.next;}
        }
        return dummy.next;
    }
}