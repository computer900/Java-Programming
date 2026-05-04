import java.util.Scanner;
public class Leapornot {
    public static void main (String[] args){
        Scanner s=new Scanner (System.in);
        int n=s.nextInt ();
        display (n);
    }
    public static void display (int n){
        if((n%4==0&&n%100!=0)||n%400==0){
            System.out.println("leap year");
        }
        else{
            System.out.println("not a leap year");
        }
    }
}