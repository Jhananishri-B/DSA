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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode temp=head;            
        while(temp!=null && temp.next!=null){    
            ListNode nextNode=temp.next;         
            int a=temp.val;
            int b=nextNode.val;   
            while(b!=0){
            int r=a%b;
            a=b;
            b=r;
            }
        ListNode newNode=new ListNode(a);
        temp.next=newNode;
        newNode.next=nextNode;
        temp=nextNode;
        }
        return head;
    }
}