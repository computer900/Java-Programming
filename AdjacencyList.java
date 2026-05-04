import java.util.*;
public class AdjacencyList{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int m=s.nextInt();
        ArrayList<ArrayList<Integer>> adj=new ArrayList<ArrayList<Integer>>();
        for(int i=0;i<m;i++){
            adj.add(new ArrayList<Integer>());
        }
        for(int i=0;i<m;i++){
            int u=s.nextInt();
            int v=s.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        System.out.println("Print edges:");
        for(int i=1;i<=n;i++){
            for(int j=0;j<adj.get(i).size();j++){
                System.out.print(adj.get(i).get(j));
            }
            System.out.println();
        }
    }
}