class Employee{
    int salary;
    public Employee(int salary){
        this.salary=salary;
    }
    public void getBonus(){
        System.out.println("Employee bonus:"+0.10*salary);
    }
}
public class Manager extends Employee{
    int salary;
    public Manager(int empsalary,int salary){
        super(empsalary);
        this.salary=salary;
    }
    public void getBonus(){
        super.getBonus();
        System.out.println("Manager bonus:"+0.20*salary);
    }
    public static void main(String[] args){
        Manager ob=new Manager(50000,60000);
        ob.getBonus();
    }
}