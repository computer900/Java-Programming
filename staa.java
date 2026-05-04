import java.util.*;
public class staa{
    public static void main(String[] args){
        Stack<String> stk=new Stack<>();
        stk.push("c");
        stk.push("c++");
        stk.push("java");
        stk.push("python");
        System.out.println(stk.peek());
        stk.pop();
        System.out.println("new top element:"+stk.peek());
     }
}