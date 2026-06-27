class Payment
{
    double amt;
    Payment(double amt)
    {
        this.amt=amt;
    }
    Payment(int cardno,int cvv,double amt)
    {//const overloading
        this.amt=amt;
    }
    Payment(String upiId,double amt)
    {//const overloading
        this.amt=amt;
    }
    double getter()
    {
        return amt;
    }
}
public class ConstructorOverloadA 
{
    public static void main(String[] args) 
    {
        Payment user1=new Payment(2000);//COD
        Payment user2=new Payment("3746328@upi",5000);
        Payment user3=new Payment(327428,333,7000);
        System.out.println(user1.getter()); 
        System.out.println(user2.getter());
        System.out.println(user3.getter());
    }
}
