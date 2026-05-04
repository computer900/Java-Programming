import java.util.Scanner;
public class Sumofdigit{
    public static void main (String[] args){
        Scanner s=new Scanner (System.in);
        int n=s.nextInt();
        display(n);
    }
    public static void display(int n){
        int count = 0;
        while(n>0){
            int digit=n%10;
            count=count+digit;
            n=n/10;
        }
        System.out.println(count);
    }
}