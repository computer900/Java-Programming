import java.util.*;
public class Queuee{
    public static void main(String[] args){
    Queue<String> q=new LinkedList<>();
    q.offer("c");
    q.offer("c++");
    q.offer("java");
    q.offer("python");
    System.out.println(q.peek());
    q.poll();
    System.out.println("new front element"+q.peek());
    }
}