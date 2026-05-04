import java.util.*;
public class Maxelement{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        int k=s.nextInt();
        display(arr,n,k);
    }
    public static void display(int[] arr,int n,int k){
        for(int i=0;i<=n-k;i++){
            int max=arr[i];
        for(int j=0;j<k;j++){
            if(arr[i+j]>max){
                max=arr[i+j];
            }
        }
        System.out.print(max+" ");
        }
    }
}