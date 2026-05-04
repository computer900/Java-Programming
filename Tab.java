import java.util.*;
public class Tab{
    public static void main(String[] args){
        ArrayList<Integer> a=new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        System.out.println(a);
        for(Integer i:a){
            System.out.print(i+" ");
        }
        System.out.println();
        System.out.println("for loop");
        for(int i=0;i<a.size();i++){
            System.out.print(a.get(i)+" ");
        }
        System.out.println();
        System.out.println("ITERATOR");
        Iterator it=a.iterator();
        while(it.hasNext()){
            System.out.print(int.next()+" ");
        }
    }
}