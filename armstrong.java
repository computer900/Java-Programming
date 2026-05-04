import java.util.Scanner;
public class armstrong{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        isarmstrong(n);
    }
    public static void isarmstrong(int n){
        int sum=0;
        int e=digitcount(n);
        int temp=n;
        while(n>0){
            int b=n%10;
            sum=sum+power(b,e);
            n=n/10;
        }
        if(temp==sum)
        System.out.println("Armstrong");
        else
        System.out.println("Not an Armstrong");  
    }
    public static int digitcount(int n){
        int count=0;
        while(n>0){
            count++;
            n=n/10;
        }
        return count;

    }
    public static int power(int b,int e){
        int pow=1;
        for(int i=1;i<=e;i++){
            pow=pow*b;
        }
        return pow;

    }
      
}