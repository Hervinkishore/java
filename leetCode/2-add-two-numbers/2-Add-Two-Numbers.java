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
        if(l1==null || l2==null){
            if(l1==null && l2==null) return l1;
            if(l1==null) return l2;
            else if(l2==null) return l1;
        }
        // int l1res=0;
        // int l2res=0;
        // int L1ind=1;
        // int L2ind=1;
        // ListNode L1=l1;
        // ListNode L2=l2;
        int rem=0;
        ListNode resNode=new ListNode();
        ListNode pointNode=resNode;
        while(l1!=null || l2!=null || rem!=0){
            if(l1!=null && l2!=null){
                if(l1.val+l2.val+rem>9){
                    resNode.val=(l1.val+l2.val+rem)%10;
                    rem=(l1.val+l2.val+rem)/10;
                    
                }
                else{
                    resNode.val=(l1.val+l2.val+rem);
                    rem=0;
                }
                l1=l1.next;
                l2=l2.next;
            }
            else if(l1!=null){
                // l1res+=L1ind*L1.val;
                // L1ind*=10;
                // L1=L1.next;
                if(l1.val+rem>9){
                    resNode.val=(l1.val+rem)%10;
                    rem=(l1.val+rem)/10;
                    
                }
                else{
                    resNode.val=(l1.val+rem);
                    rem=0;
                }
                l1=l1.next;

            }
            else if(l2!=null){
                // l2res+=L2ind*L2.val;
                // L2ind*=10;
                // L2=L2.next;
                if(l2.val+rem>9){
                    resNode.val=(l2.val+rem)%10;
                    rem=(l2.val+rem)/10;
                    
                }
                else{
                    resNode.val=(l2.val+rem);
                    rem=0;
                }
                
                l2=l2.next;
            }
            else{
                resNode.val=rem;
                rem=0;
            }
            if(l1 != null || l2 != null || rem != 0){
                resNode.next = new ListNode();
                resNode = resNode.next;
            }   
        }
        return pointNode;
    }
}