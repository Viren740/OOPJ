
abstract class BankAccount 
{
    double balance;

    BankAccount(double balance) 
    {
        this.balance = balance;
    }
    abstract void deposit(double amount);
    abstract void withdraw(double amount);
}
class SavingsAccount extends BankAccount 
{
    SavingsAccount(double balance) 
    {
        super(balance);
    }
    void deposit(double amount) 
    {
        balance = balance + amount;
        System.out.println("saving Account Deposit: " + amount);
        System.out.println("Balance: " + balance);
    }
    void withdraw(double amount) 
    {
        balance = balance - amount;
        System.out.println("saving Account Withdraw: " + amount);
        System.out.println("Balance: " + balance);
    }
}
class CurrentAccount extends BankAccount 
{
    CurrentAccount(double balance) 
    {
        super(balance);
    }
    void deposit(double amount) 
    {
        balance = balance + amount;
        System.out.println("current Account Deposit: " + amount);
        System.out.println("Balance: " + balance);
    }
    void withdraw(double amount) 
    {
        balance = balance - amount;
        System.out.println("current Account Withdraw: " + amount);
        System.out.println("Balance: " + balance);
    }
}
public class BankDemo {
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount(100000);
        CurrentAccount c = new CurrentAccount(100000);
        s.withdraw(30000);
        c.withdraw(50000);
    }
}
