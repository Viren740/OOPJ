//Throws: method

import java.util.Scanner;

class DUException extends Exception
{
    DUException(String msg)
    {
        super(msg);
    }
}
class BankExp
{
    int acc_n;
    double bal;
    BankExp(int acc_n)
    {
        this.acc_n=acc_n;
        this.bal=1000;
    }
    double dispBal()
    {
        return this.bal;
    }
    void creditBal(double amt)
    {
        bal=bal+amt;
    }
    void debitBal(double amt) throws DUException,NullPointerException
    {
        if((bal-amt)<1000)
            {
            //dont debit
            throw new DUException("can't debit");
        }
        else{
            bal=bal-amt;
        }
        
    }
}
public class ThrowsClauseB
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int ch;
        while(true)
            {
            //while
        System.out.print("enter choice:");        
        System.out.println("1:disp\n2:credit\n3:debit\n4:exit");
        ch=sc.nextInt();
        BankExp b1=new BankExp(111);
        switch (ch)
         {
            case 1:System.out.println("bal:"+b1.dispBal());                
                break;
            case 2:System.out.print("enter amt to credit:");
                    double cAmt=sc.nextDouble();
                    b1.creditBal(cAmt);
                    System.out.println("after credit:"+b1.dispBal());
                    break;
            case 3:System.out.println("Enter amt to detbit");
                    double dAmt=sc.nextDouble();
                try 
                {
                    b1.debitBal(dAmt);
                } catch (Exception e) 
                {
                    System.out.println("inside catch:"+e.toString());
                } 
                    System.out.println("after debit:"+b1.dispBal());
                    break;
            case 4:System.exit(0);
                    sc.close();
                    break;
            default:
                System.out.println("invalid choice");

                break;
        }//switch
        }//while
    }//main
}
