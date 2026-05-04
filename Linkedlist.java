import java.util.Scanner;
class Node{
    int data;
    Node next;
    public Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class Linkedlist{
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
    public static void display(){
        temp=head;
        while(temp!=null){
           System.out.println(temp.data+" ");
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
      System.out.println("Insert  element at first");
      int a=s.nextInt();
      insert first(a);
      display();

      
    }
}