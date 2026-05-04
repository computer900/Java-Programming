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
public class LCA{
    public static Node create(){
        Scanner s=new Scanner(System.in);
        int data=s.nextInt();
        if(data<=0){
            return null;
        }
        Node newnode=new Node(data);
        System.out.println("Enter left child of "+data);
        newnode.left=create();
        System.out.println("Enter right child of "+data);
        newnode.right=create();
        return newnode;
    }
    public static Node lca(Node root,int p,int q){
        if(root==null||root.data==p||root.data==q){
            return root;
        }
        Node left=lca(root.left,p,q);
        Node right=lca(root.right,p,q);
        if(left==null){
            return right;
        }
        else if(right==null){
            return left;
        }
        else{
            return root;
        }
    }
    public static void main(String[] args){
        Node root=null;
        root=create();
        Node result=lca(root,4,6);
        System.out.println(result.data);
    }
}