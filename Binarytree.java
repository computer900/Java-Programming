import java.util.*;
class Node{
    int data;
    Node left;
    Node right;
    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
}
public class Binarytree{
    public static Node create(){
        Scanner s=new Scanner(System.in);
        int data=s.nextInt();
        if(data<=0){
            return null;
        }
        Node newnode=new Node(data);
        System.out.println("Enter left cild of "+data);
        newnode.left=create();
        System.out.println("Enter right child of "+data);
        newnode.right=create();
        return newnode;
    }
    public static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static void preorder(Node root){
        if(root==null){
            return;
        }
        preorder(root.left);
        System.out.print(root.data+" ");
        preorder(root.right);
    }
    public static void postorder(Node root){
        if(root==null){
            return;
        }
        postorder(root.left);
        System.out.print(root.data+" ");
        postorder(root.right);
    }
    public static void levelorder(Node root){
       Queue<Node> q=new LinkedList<Node>();
       ArrayList<ArrayList<Integer>> list=new ArrayList<ArrayList<Integer>>();
       q.offer(root);
       while(!q.isEmpty()){
          ArrayList<Integer> a=new ArrayList<Integer>();
          for(int i=0;i<q.size();i++){
               if(q.peek().left!=null){
                    q.offer(q.peek().left);
                }
                if(q.peek().right!=nul\l){
                   q.offer(q.peek().right);
                }
                a.add(q.poll().data);
            }
            list.add(a);
        }
        System.out.println(list);
    }
    public static void main(String[] args){
        Node root=null;
        root=create();
        System.out.println("INORDER TRAVERSAl");
        inorder(root);
        System.out.println("PREORDER TRAVERSAl");
        preorder(root);
        System.out.println("POSTORDER TRAVERSAl");
        postorder(root);
        System.out.println("LEVELORDER TRAVERSAl");
        levelorder(root);
    }
}