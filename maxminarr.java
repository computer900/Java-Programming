import java.util.Scanner;
public class maxminarr{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        display(arr,n);
    }
    public static void display(int[] arr,int n){
        int max=arr[0];
        int min=arr[0];
         for(int i=1;i<n;i++){
            if(arr[i]> max){
                max=arr[i];
            }
            if(arr[i]< min){
                min=arr[i];
            }
            System.out.println("max="+max); 
            System.out.println("min="+min);
         }
    }
}