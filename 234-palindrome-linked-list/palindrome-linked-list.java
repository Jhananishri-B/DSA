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
    public boolean isPalindrome(ListNode head) {
        boolean ispalindrome=true;
        ListNode fast=head;
        ListNode slow=head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        ListNode prev=null;
        ListNode curr=slow;
        while(curr!=null){
            ListNode nextNode=curr.next;
            curr.next=prev; // now the connection to the second half is broken , the 2 in the first half now points to null, 
            prev=curr;
            curr=nextNode;
        }
    
        ListNode left=head;  // now head has only 2 elements , 1 and 2
        ListNode right=prev;
        while(right!=null){
            if(right.val!=left.val){
                ispalindrome=false;
                return false;
            }
            left=left.next;
            right=right.next;
        }
    return true;    
    }
}