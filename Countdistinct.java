import java.util.*;
public class Countdistinct{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        int k=s.nextInt();
        printdistinct(arr,n,k);
    }
    public static void printdistinct(int[] arr,int n,int k){
        for(int i=0;i<=n-k;i++){
            Set<Integer> s=new HashSet<Integer>();
            for(int j=0;j<k;j++){
                s.add(arr[i+j]);
            }
            System.out.print(s.size()+" ");
        }
    }
}