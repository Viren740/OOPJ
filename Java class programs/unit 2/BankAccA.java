//pin: if pin is correct then show balance
import java.util.Scanner;
class AccountA
{
    int acc_no;
    double balance;
    private int pin;
    void setter(int acc_no,double balance,int pin)
    {
        this.acc_no=acc_no;
        this.balance=balance;
        this.pin=pin;
    }
    void getter(int p)
    {
        if(pin==p)
        {
            System.out.println(acc_no+":"+balance);
        }
        else
        {
            System.out.println("Wrong PIN!");
        }        
    }
}
public class BankAccA 
{
    public static void main(String[] args)
     {
        AccountA b1=new AccountA();
        AccountA b2=new AccountA();
        //ask user to set PIN
        Scanner sc=new Scanner(System.in);
        System.out.print("set pin for b1:");
        // int pin1=sc.nextInt();
        b1.setter(1111,200000.56,sc.nextInt());
        System.out.print("set pin for b2:");
        b2.setter(2222,500000.89,sc.nextInt());
        System.out.println("now value for both acc is set");
        System.out.print("want to chk bal for B1? enter PIN:");
        b1.getter(sc.nextInt());//user will enter PIN
        System.out.print("want to chk bal for B2? enter PIN:");
        b2.getter(sc.nextInt());
     }
}
