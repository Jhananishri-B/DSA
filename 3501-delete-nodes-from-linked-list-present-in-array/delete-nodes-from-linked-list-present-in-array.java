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
    public ListNode modifiedList(int[] nums, ListNode head) {
        //List<Integer> list=new ArrayList<>(); O(n*m) , so reducing to hashset
        HashSet<Integer> set=new HashSet<>();
        ListNode dummy=new ListNode(-1);
        for(int num:nums){
            //list.add(num);
            set.add(num);
        }
        ListNode start=head;
        ListNode temp=dummy;
        while(start!=null){
            if(!set.contains(start.val)){
                temp.next=start;
                temp=temp.next; 
            }
            start=start.next;            
        }
        temp.next=null;
        return dummy.next;               
    }
}