import java.util.Scanner;
public class Trappingrain{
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
        int water=0;
        int leftmax=0;
        int rightmax=0;
        while(l<r){
            if(arr[l]<=arr[r]){
                if(arr[l]>=leftmax){
                  leftmax=arr[l];
                }
                else{
                  water=water+leftmax-arr[l];
                }
                  l++;
            }
            else{
                if(arr[r]>=rightmax){
                  rightmax=arr[r];
                }
                else{
                  water=water+rightmax-arr[r];
                }
                  r--;

                }
            }
             System.out.println(water);
        }
    }

