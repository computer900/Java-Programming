interface Shape{
    double area(int radius);
    int a=10;
}
public class Circle implements Shape{
    public double area (string[] args){
         return Math.PI*radius*radius;
    }
    public static void main(String[] args){
        Circle ob=new Circle();
        System.out.println(ob.area(5));
        System.out.println(Shape.a);
    }
}