interface Addition{
    public abstract int add(int a,int b);
}
interface Subtraction{
    public abstract int sub(int a,int b);
}
public class Calculator implements Addition,Subtraction{
    public int add(int a,int b){
        return a+b;
    }
    public int sub(int a,int b){
        return a-b;
    }
    public static void main(String[] args){
        Calculator ob=new Calculator();
        System.out.println(ob.add(10,7));
        System.out.println(ob.sub(10,7));
    }
}