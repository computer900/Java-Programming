import java.util.*;
public class Capci{
    public static void main(String[] args){
        Vector<Integer> v=new Vector<>(20);
        System.out.println(v.capacity());
        System.out.println(v.size());
        for(int i=1;i<=20;i++){
            v.add(i);
        }
        System.out.println(v.capacity());
        System.out.println(v.size());
        v.add(11);
        System.out.println(v.capacity());
        System.out.println(v.size());
    }
}