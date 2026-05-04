class Animal{
    public void makesound(){
        System.out.print("Animal makes noises");
    }
}
public class Dog extends Animal{
    public void bark(){
        System.out.println("Barking");
    }
    public static void main(String[] args){
        Dog d=new Dog();
        d.makesound();
        d.bark();
    }
}