class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null || k==0) return head;
        ListNode temp=head,tail=null,newhead=null;
        int mov=1,c=0;
        while(temp!=null){
            c++;
            tail=temp;
            temp=temp.next;
        }
        k=k%c;
        if(k==0) return head;
        c=c-k;
        temp=head;
        while(mov<c){
            temp=temp.next;
            mov++;
        }
        newhead=temp.next;
        temp.next=null;
        tail.next=head;
        return newhead;
    }
}