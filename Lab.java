import java.util.*;
public class Lab{
    public static void main(String[] args){
        ArrayList a=new ArrayList();
        a.add(10);
        a.add(173.77);
        a.add("java");
        a.add('s');
        a.add(true);
        a.add("java");
        a.add(1,"python");
        System.out.println(a);
        int len=a.size();
        System.out.println(len);
        System.out.println(a.get(3));
        a.remove(1);
        System.out.println(a);
        if(a.contains("python")){
            System.out.println("present in the list");
        }
        else{
            System.out.println("not present in the list");
        }
    }
}