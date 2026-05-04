import java.util.*;
public class Minstack{
    int min;
    Stack<Integer> s;
    public Minstack(){
        s=new Stack<Integer>();
        min=Integer.MAX_VALUE;
    }
    public static void main(String[] args){
        Minstack ob=new Minstack();
        ob.push(12);
        ob.push(15);
        ob.push(10);
        ob.getmin();
        ob.pop();
        ob.getmin();
        ob.peek();
    }
    public void push(int data){
        if(s.isEmpty()){
            s.push(data);
            min=data;
        }
        else if(data>min){
            s.push(data);
        }
        else{
            s.push(2*data-min);
            min=data;
        }
    }
    public void pop(){
        if(s.isEmpty()){
            System.out.print("stack underflow");
        }
        int top=s.pop();
        if(top<min){
            min=2*min-top;
        }
    }
    public void getmin(){
        System.out.println("Minimum:"+min);
    }
    public void peek(){
        int top=s.peek();
        if(top<min){
            System.out.println("Top element:"+min);
        }
        else{
             System.out.println("Top element:"+top);
        }
    }
}