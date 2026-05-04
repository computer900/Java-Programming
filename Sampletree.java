import java.util.*;
public class Sampletree{
    public static void main(String[] args){
        TreeMap<Integer,String> hm=new TreeMap<>();
        hm.put(2,"c");
        hm.put(1,"c++");
        hm.put(4,"java");
        hm.put(3,"python");
        hm.put(null,"css");
        hm.put(null,"html");
        System.out.println(hm);
        System.out.println(hm.get(1));
        if(hm.containsKey(5)){
            System.out.println("key is present");
        }
        else{
            System.out.println("key is not present");
        }
        for(Map.Entry<Integer,String> entry:hm.entrySet()){
             System.out.println(entry.getKey()+" "+entry.getValue());
        }
    }
}