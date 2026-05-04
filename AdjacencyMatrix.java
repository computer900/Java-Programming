import java.util.*;
public class AdjacencyMatrix{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int m=s.nextInt();
        int[] [] mat=new int[n+1] [n+1];
        for(int i=0;i<m;i++){
            int u=s.nextInt();
            int v=s.nextInt();
            mat[u] [v]=1;
            mat[v] [u]=1;
        }
        System.out.println("Print edges:");
        for(int i=0;i<=n;i++){
            for(int j=0;j<=n;j++){
                if(mat[i] [j]==1){
                    System.out.println(i+" "+j);
                }
            }
        }
    }
}