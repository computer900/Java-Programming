abstract class Mathematics{
    public void add(int a,int b){
        System.out.println(a+b);
    }
    public abstract int multiply(int a,int b); 
}
public class Numbers extends Mathematics{
    public int multiply(int a,int b){
        return a*b;
    }
    public static void main(String[] args){
        Numbers ob=new Numbers();
        System.out.println(ob.multiply(7,8));
        ob.add(7,8);
    }
}