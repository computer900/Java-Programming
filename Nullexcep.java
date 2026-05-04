public class Nullexcep{
    int a=10;
    public static void main(String[] args){
        Nullexcep ob=new Nullexcep();
        System.out.println(ob.a);
        ob=null;
        try{
        System.out.println(ob.a);
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println("completed");
    }
}