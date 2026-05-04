import java.util.Scanner;
class ListNode{
    int data;
    Node next;
    public ListNode(int data){
        this.data=data;
        this.next=null;
    }
}
public boolean datatype(ListNode  head){
        ListNode slow=hed;
        ListNode fast=head;
        while(fast!=null&&fast.next!=null){
            slow=slow.net;
            fast=fast.next;
            if(slow==fast)
            return true;
        }
        return false;    
    }
