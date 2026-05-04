import java.util.Scanner;
class Node{
    int data;
    Node next;
    public Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class Linkedlistimplement{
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
    public static void insert_first(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
        }
        else{
            newnode.next=head;
            head=newnode;
        }
    }
    public static void insert_end(int data){
        Node newnode=new Node(data);
        temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnode;
    }
    public static void insert_at_location(int data,int pos){
        Node newnode=new Node(data);
        temp=head;
        int i=1;
        while(i<pos-1){
            temp=temp.next;
            i++;   
        }
        newnode.next=temp.next;
        temp.next=newnode;
    }
    public static void display(){
        temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static void delete_first(){
        if(head==null){
            System.out.println("List is empty");
        }
        else{
            head=head.next;
        }
    }
    public static void delete_end(){
        temp=head;
        Node prev=null;
        while(temp.next!=null){
            prev=temp;
            temp=temp.next;
        }
        prev.next=null;
    }
    public static void delete_at_position(int pos){
        temp=head;
        int i=1;
        while(i<pos-1){
            temp=temp.next;
            i++;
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
        display();
        System.out.println();
        System.out.println("Insert element at first:");
        int a=s.nextInt();
        insert_first(a);
        display();
        //
        System.out.println();
        System.out.println("Insert element at end:");
        int b=s.nextInt();
        insert_end(b);
        display();
        //
        System.out.println();
        System.out.println("Insert element at position:");
        int c=s.nextInt();
        System.out.println(" enter position:");
        int pos=s.nextInt();
        insert_at_location(c,pos);
        display();
        //
        System.out.println();
        delete_first();
        System.out.println("After deletion:");
        display();
        //
        System.out.println();
        delete_end();
        System.out.println("After deletion at end:");
        display();
        //
        System.out.println();
        System.out.println("delete element at position:");
        int posi=s.nextInt();
        delete_at_position(posi);
        System.out.println(" after delete position:");
        display();

    }
}