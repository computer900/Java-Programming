import java.util.Scanner;
public class pascaltri{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        display(n);
    }
    public static void display(int n){
        for(int i=0;i<n;i++){
            int number=1;
            for(int s=1;s<n-i;s++){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){ 
                if(j==0){
                    System.out.print(number+" ");
                }
                else{
                    number=number*(i-j+1)/j;
                    System.out.print(number+" ");
                }
            }
            System.out.println();
        }
    }
}