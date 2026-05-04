class Studentdetails{
    private int age;
    private String name;
    public void setName(String name){
        if(name!=null && !name.isEmpty())
            this.name=name;
        else
            System.out.println("invalid name");
    }
    public void setAge(int age){
        if(age>0)
            this.age=age;
        else
            System.out.println("invalid age");
    }
    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }
}
public class Details{
    public static void main (String[] arg){
    Studentdetails ob=new Studentdetails();
    ob.setAge(20);
    ob.setName("raj");
    System.out.println(ob.getAge());
    System.out.println(ob.getName());
   }
}
