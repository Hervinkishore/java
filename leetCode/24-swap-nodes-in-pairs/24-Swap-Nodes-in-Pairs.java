class Solution {
    public ListNode swapPairs(ListNode head) {
        if(head==null) return null;
        if(head!=null && head.next==null)
            return head;

        ListNode newHead=head.next;
        ListNode dummy=head;
        ListNode prev=null;
        ListNode last=null;

        while(dummy!=null && dummy.next!=null){
            prev=dummy;
            dummy=dummy.next;
            prev.next=dummy.next;
            dummy.next=prev;

            if(last!=null)
                last.next=dummy;

            last=prev;
            dummy=dummy.next.next;
        }
        return newHead;
    }
}