import java.util.*;
public class Nextgreater{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        print(arr,n);
    }
    public static void print(int[] arr,int n){
        Stack <Integer> s=new Stack<Integer>();
        int[] nge=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty()&&s.peek()<=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nge[i]=-1;
            }
            else{
                nge[i]=s.peek();
            }
            s.push(arr[i]);
        }
        for(int i=0;i<nge.length;i++){
            System.out.print(nge[i]+" ");
        }
    }
}