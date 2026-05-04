import java.util.Scanner;
class Node{
    int data;
    Node next;
    public Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class Reverselinklist{
    public static Node head=null;
    public static Node temp=null;
    public static void create(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=temp=newnode;
        }
        else{
           temp.next=newnode;
           temp=newnode;
        }
    }
    public static void reverse(){
        temp=head;
        Node prev=null;
        Node nextnode=head;
        while(temp!=null){
            nextnode=temp.next;
            temp.next=prev;
            prev=temp;
            temp=nextnode;
        }
        head=prev;
    }

    public static void display(){
        System.out.println("Created nodes are:");
        temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }

    }
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        while(true){
            String str=s.next();
            try{
                create(Integer.parseInt(str));
            }
            catch(Exception e){
                break;
            }
        }
        reverse();
        display();
    }
}