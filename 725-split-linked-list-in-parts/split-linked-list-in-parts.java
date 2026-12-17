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
    public ListNode[] splitListToParts(ListNode head, int k) {        
        ListNode[] res=new ListNode[k];
        int l=0;
        ListNode temp=head;
        while(temp!=null){
            l+=1;
            temp=temp.next;
        }
        temp=head;
        int part=l/k;
        int rem=l%k;        
        for(int i=0;i<k;i++){  
            int curr=part;
            res[i]=temp;
            if(rem!=0){
                curr++;
                rem--;
            }
            for(int j=1;j<curr;j++){
                temp=temp.next; 
            }
            if(temp!=null){ 
            ListNode nextNode=temp.next;
            temp.next=null;
            temp=nextNode;
            }
        }
    return res;    
    }
}