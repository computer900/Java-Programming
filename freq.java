import java.util.*;
public class freq{
    public static void main(String[] ags){
        Scanner s=new Scanner(System.in);
        String str=s.nextLine();
        frequency(str);
    }
    public static void frequency(String str){
        String[] arr= str.split(" ");
        LinkedHashMap<String,Integer> hm=new LinkedHashMap<>();
        for(int i=0;i<arr.length;i++){
            if(hm.containsKey(arr[i])){
                hm.put(arr[i], hm.get(arr[i])+1);
            }
            else{
                hm.put(arr[i],1);
            }
        }
        for(Map.Entry<String,Integer> entry:hm.entrySet()){
            System.out.println(entry.getKey()+" "+entry.getValue());
        }
    }
}        