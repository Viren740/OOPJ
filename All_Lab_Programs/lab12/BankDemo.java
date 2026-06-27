import java.util.Scanner;
class InSufficientFundException extends Exception {
    public InSufficientFundException() {
        System.out.println("Error: Insufficient balance! Minimum balance must be maintained.");
    }
}
class Account {
    double balance;
    final double MIN_BALANCE = 1000;
    Account(double balance) {
        this.balance = balance;
    }
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
        System.out.println("Balance: " + balance);
    }
    void withdraw(double amount) throws InSufficientFundException {
        if ((balance - amount) < MIN_BALANCE) {
            throw new InSufficientFundException();
        } else {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
            System.out.println("Balance: " + balance);
        }
    }
    void showBalance(){
        System.out.println(+balance);
    }
}
public class BankDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account acc = new Account(5000);
        int choice;
        double amount;

        do {
            System.out.println();
            System.out.println("BANK MENU");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    amount = sc.nextDouble();
                    acc.deposit(amount);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    amount = sc.nextDouble();
                    try {
                        acc.withdraw(amount);
                    } catch (InSufficientFundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 3:
                    acc.showBalance();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}