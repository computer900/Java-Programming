import java.util.*;
public class Balancedornot{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        String str=s.next();
        boolean b=validornot(str);
        if(b==true)
            System.out.println("Balanced");
        else
            System.out.println("Unblanced");
    }
    public static boolean validornot(String str){
        Stack<Character> st=new Stack<Character>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='['||ch=='('||ch=='{'){
                st.push(ch);
            }
            else{
                if(!st.isEmpty()){
                char top=st.peek();
                if((ch==')'&&top=='(')||(ch==']'&&top=='[')||(ch=='}'&&top=='{')){
                    st.pop();
                }
            }
            else{
                return false;
              }
            }
        }
        if(st.isEmpty())
             return true;
        else
             return false;
    }
}