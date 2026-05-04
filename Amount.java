class BalanceAmount{
    private int balance;
    public void deposit (int amt){
        if(amt>0)
            balance = balance+amt;
        else
            System.out.println("amt must be +ve");
    }
    public void withdraw(int amt){
        if(amt>0 && amt<=balance)
           balance=balance-amt;
        else
           System.out.println("insufficient balance");
    }
    public int getBalance(){
        return balance;
    }
}
public class Amount{
    public static void main(String[] args){
        BalanceAmount ob=new BalanceAmount();
        ob.deposit(10000);
        ob.deposit(10000);
        ob.withdraw(5000);
        ob.withdraw(25000);
        System.out.println("Balance amt:"+ob.getBalance());
    }
}
