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
    public ListNode middleNode(ListNode head) {
        ListNode fast=head;
        ListNode slow=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
        // while(dummy!=null){
        //     lst.add(dummy.val);
        //     dummy=dummy.next;
        // }
        // int mid=lst.size()/2;
        // dummy=head;
        // for(int i=0;i<mid;i++){
        //     dummy=dummy.next;
        // }
        // return dummy;

    }
}