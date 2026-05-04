import java.util.*;
public class pairsum{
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
        HashMap<Integer,Integer> hm=new HashMap<>();
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(hm.containsKey(target-arr[i])){
                list.add(hm.get(target-arr[i]));
                list.add(i);
            }
            else{
                hm.put(arr[i],i);
            }
        }
        System.out.println(list);
    }
}