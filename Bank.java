class BankAccount{
    private double balance;
    BankAccount(double initialbalance){
        if(initialbalance<0){
            throw new IllegalArgumentException(
                "Initial balance is not valid"
            );
        }
        this.balance=initialbalance;
    }
    public double getbalance(){
        return balance;
    }
}
public class Bank {
    public static void main(String[]args){
    BankAccount b=new BankAccount(20000.0);
    System.out.print(b.getbalance());
    }
}
