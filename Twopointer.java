import java.util.Scanner;
public class Twopointer{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        pointer(arr,n);
    }
    public static void pointer (int[] arr,int n){
        int l=0;
        int r=n-1;
        int max=0;
        while(l<r){
            int water=(r-l)*Math.min(arr[l],arr[r]);
            if(water>max){
                max=water;
            }
            if(arr[l]<arr[r]){
                l++;
            }
            else{
                r--;
            }
        }
        System.out.println(max);
    }
}