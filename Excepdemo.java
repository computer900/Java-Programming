public class Excepdemo{
    public static void main(String[] args){
        System.out.println("multi-catch block");
        try{
            int a=10/0;
        }
        catch(IndexOutOfBoundsException e){
            System.out.println("1: "+e);
        }
        catch(RuntimeException e){
            System.out.println("2: "+e);
        }
        catch(Exception e){
            System.out.println("3: "+e);
        }
        System.out.println("completed");
    }
}