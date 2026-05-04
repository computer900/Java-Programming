public class Students {
    String name;
    int age;
    float marks;
    public Students (String name, int age,float marks ) {
        this. name = name;
        this. age = age;
        this. marks = marks;
    }
    public void display () {
        System.out.println ("Name: " +name);
        System.out.println ("Age: " +age);
        System.out.println ("Marks: " +marks);
    }
    public static void main (String[] args) {
        Students s1=new Students("Kiru",21,70.7f);
        Students s2=new Students("Nathiya",21,70.7f);
        Students s3=new Students("Thilaga",21,70.7f);
        s3.display();
    }
}