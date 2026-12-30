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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode curr = head ;
        for(int i=0;i<k;i++){
            if(curr==null){
                return head;
            }
            curr = curr.next;
        }
        curr = head;
        int count=0;
        ListNode prev = null;
        while(curr!=null && count<k){
            ListNode agla = curr.next;
            curr.next = prev;
            prev = curr;
            curr=agla;
            count++;
        }
        head.next = reverseKGroup(curr,k);
        return prev;
    }
}