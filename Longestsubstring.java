import java.util.*;
public class Longestsubstring{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        String str=s.nextLine();
        maxsubstring(str);
     }
     public static void maxsubstring(String str){
        int max=0;
        boolean[] vis=new boolean[26];
        int i=0;
        int j=0;
        while(j<str.length()){
            while(vis[str.charAt(j)-'a']==true){
              vis[str.charAt(i)-'a']=false;
              i++;
            }
            vis[str.charAt(j)-'a']=true;
            int count=j-i+1;
            if(count>max){
                max=count;
            }
            j++;
        }
        System.out.println(max);
     }
}