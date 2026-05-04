import java.util.Scanner;
public class binarysearch{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        int key=s.nextInt();
        search(arr,n,key);
    }
    public static void search(int[] arr,int n,int key){
         int l=0;
         int r=n-1;
         int index=-1;
         while (l<=r) {
          int mid=(l+r)/2;
          if(arr[mid]==key) {
             index =mid;
             break;
          }
          else if(key>arr[mid]) {
               l=mid+1;
          }
          else {
                r=mid-1;
          }
         }
         if(index==-1) {
           System.out.println("Element not found");
        }
        else {
            System.out.println("Element "+key +" found at index "+index);
        }
    }
}