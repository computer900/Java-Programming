import java.util.*;
public class pairsumwithouthash{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        int target=s.nextInt();
        display(arr,n,target);
    }
    public static void display(int[] arr,int n,int target){
        int i=0;
        int j=n-1;
        boolean ispair=false;
        while(i<j){
            if(arr[i]+arr[j]==target){
                ispair=true;
                break;
            }
            else if (arr[i]+arr[j]<target){
                i++;
            }
            else if (arr[i]+arr[j]>target){
                j--;
            }
        }
        if (ispair==true)
            System.out.println(ispair);
        else 
            System.out.println(ispair);
    }
}
