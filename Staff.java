class Manager {
    private int salary=50000;
    public void display(){
        System.out.println(salary);
    }
} 
public class Staff{
    public static void main(String[] args) {
        Manager ob=new Manager();
        ob.display();
    }
}