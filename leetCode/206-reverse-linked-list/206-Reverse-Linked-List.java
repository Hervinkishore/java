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
    public ListNode reverseList(ListNode head) {
        if(head==null) return null;
        List<Integer> lst=new ArrayList<Integer>();
        ListNode dummy=head;
        while(dummy!=null){
            lst.add(dummy.val);
            dummy=dummy.next;
        }
        ListNode result=new ListNode();
        dummy=result;
        for(int i=lst.size()-1;i>=0;i--){
            dummy.val=lst.get(i);
            if(i>0){
            dummy.next=new ListNode();
            dummy=dummy.next;
            }
        }
        return result;
    }
}