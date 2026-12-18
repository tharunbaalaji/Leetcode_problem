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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Stack<Integer>s1=new Stack<>();
        Stack<Integer>s2=new Stack<>();
        ListNode temp1=l1;
        while(temp1!=null)
        {
            s1.push(temp1.val);
            temp1=temp1.next;
        }
        ListNode temp2=l2;
        while(temp2!=null)
        {
            s2.push(temp2.val);
            temp2=temp2.next;
        }
        ListNode l3=new ListNode(0);
        ListNode head=l3;
        int carry=0;
        Stack<Integer>s3=new Stack<>();
        while(!s1.isEmpty()||!s2.isEmpty()||carry!=0)
        {
            int val1=(s1.isEmpty())?0:s1.pop();
            int val2=(s2.isEmpty())?0:s2.pop();
            int sum=val1+val2+carry;
            carry=sum/10;
            int digit=sum%10;
           s3.push(digit);

        }
        ListNode t=head;
        
        while(!s3.isEmpty())
        {
            t.next=new ListNode(s3.pop());
            t=t.next;
        }
        return head.next;
        
        
    }
}