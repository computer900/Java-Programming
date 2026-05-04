class InsufficientFundsException extends Exception{
    public InsufficientFundsException(String str){
        super(str);
    }
}
class BalanceAmount{
    private int balance;
    public void deposit(int amt){
        if(amt>0)
          balance=balance+amt;
        else
          System.out.println("amt must be +ve");
    }
    public void withdraw(int amt) throws InsufficientFundsException {
        if(amt>0 && amt<=balance)
          balance=balance-amt;
        else
          throw new InsufficientFundsException("insufficient balance");
    } 
    public int getBalance(){
        return balance;
    }
}
public class Balance{
    public static void main(String[] args){
        BalanceAmount ob=new BalanceAmount();
        ob.deposit(10000);
        ob.deposit(10000);
        try{
            ob.withdraw(25000);
        }
        catch(Exception e){
            System.out.println(e);
        }
        System.out.println(ob.getBalance());
    }
}