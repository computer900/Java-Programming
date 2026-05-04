public class Shape{
    public double area(int radius){
        return Math.PI*radius*radius;
    }
    protected double area(double length,double breadth){
        return length*breadth;
    }
    public static double area(float base,float height){
        return 0.5f*base*height;
    }
    public static void main(String[] args){
        Shape ob=new Shape();
        System.out.println(ob.area(0.5f,0.5f));
    }
}