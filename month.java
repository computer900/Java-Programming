import java.util.*;
public class month{
    public static void main(String[] args){
        String str="03/04/2026";
        String[] arr=str.split("/");
        for(int i=0;i<arr.length;i++){
           System.out.println(arr[i]);
        }
    }
}