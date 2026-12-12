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
    public int getDecimalValue(ListNode head) {
        ListNode temp=head;
        String bin="";
        while(temp!=null){
           bin=bin+ temp.val;
           temp=temp.next;
        }
        int ans=Integer.parseInt(bin,2);
        return ans;
    }
}