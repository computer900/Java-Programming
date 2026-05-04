import java.util.*;
public class loop{
    public static void main(String[] args){
        ArrayList<String> list=new ArrayList<>(
        Arrays.asList("ECE","EEE","Mech","IT"));
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i)+" ");
        }
    }
}