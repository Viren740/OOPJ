import java.util.Scanner;

abstract class BankAccount{
    double balance;

    abstract void deposit(double amount); 
    abstract void withdraw(double amount); 

    void showBalance(){
        System.out.println("balance is : "+balance);
    }
}
class SavingsAccount extends BankAccount{
    SavingsAccount(double initialAmt){
        balance = initialAmt;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Savings : Deposited amount : "+amount);
        System.out.println("Savings : balance after deposite : "+balance);
    }

    @Override
    public void withdraw(double amount) {
        if(balance >= amount){
            balance -= amount;
            System.out.println("Savings : Withdrawed amount : "+amount);
        }
        else{
            System.out.println("Insufficient fund is savings acc");
        }
        System.out.println("Savings : balance after withdrawal : "+balance);
    }
}
class CurrentAccount extends BankAccount{
    CurrentAccount(double initialAmt){
        balance = initialAmt;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Current : Deposited amount : "+amount);
        System.out.println("Current : balance after deposite : "+balance);
    }

    @Override
    public void withdraw(double amount) {
        if(balance >= amount){
            balance -= amount;
            System.out.println("Current : Withdrawed amount : "+amount);
        }
        else{
            System.out.println("Insufficient fund is savings acc");
        }
        System.out.println("Current : balance after withdrawal : "+balance);
    }
}
public class BankAccDemo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("enter initial balance of savings account : ");
        double savInt = sc.nextDouble();
        BankAccount sav = new SavingsAccount(savInt);

        System.out.print("Savings : enter amount to deposite : ");
        double savDep = sc.nextDouble();
        sav.deposit(savDep);

        System.out.print("Savings : enter amount to withdraw : ");
        double savWith = sc.nextDouble();
        sav.withdraw(savWith);

        System.out.print("enter initial balance of current account : ");
        double curInt = sc.nextDouble();
        BankAccount curr = new CurrentAccount(curInt);

        System.out.print("Savings : enter amount to deposite : ");
        double curDep = sc.nextDouble();
        curr.deposit(curDep);

        System.out.print("Savings : enter amount to withdraw : ");
        double curWith = sc.nextDouble();
        curr.withdraw(curWith);

        sc.close();
    }
}