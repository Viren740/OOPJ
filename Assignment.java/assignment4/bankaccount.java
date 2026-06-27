import java.util.Scanner;

class bank {
    int Ac_No;
    int Balence;
    int Pin;
    
    void setter(int a, int b, int p) {
        Ac_No = a;
        Balence = b;
        Pin = p;
    }
    
    void getter(int p, int a) {
        if (Pin == p && Ac_No == a) {
            System.out.print("balance is :" + Balence);
        } else {
            System.out.print("invalid pin or account no :");
        }
    }
}
public class bankaccount {
    public static void main(String[] args) {
        bank b1 = new bank();
         Scanner sc = new Scanner(System.in);
        System.out.print("Set the pin for your account: ");
        b1.setter(12345, 100000, sc.nextInt());
        System.out.print("Enter the account no. ");
        int acc=sc.nextInt();
        System.out.print("Enter your pin :");
        int pin=sc.nextInt();
        b1.getter(pin,acc);
    }
}
