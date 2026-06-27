
class Bank{
     int accno;
     double money;
     static String bankname ="SBI";
     static double interest = 5;
    Bank(int accno,double money){
        this.accno=accno;
        this.money=money;
    } 
    void display(){
        System.out.println(+accno+":"+money+":"+bankname+":"+interest);
    }
}
public class BankAccount {
    public static void main(String[] args) {
        Bank c1= new Bank(1111, 500000);
        Bank c2=new Bank(22222, 250000);
        c1.display();
        Bank.bankname="RNSB";
        c1.display();
        c2.display();
    }
}