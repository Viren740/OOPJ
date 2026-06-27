class BankAccountB{
    double intrRate=6.5;
    BankAccountB(double intrRate){
        this.intrRate=intrRate;
        System.out.println("Parent Constructor:");
    }
    void display(){
        System.out.println("Parent:intr:"+intrRate);
    }
}
class SavingAccB extends BankAccountB{
    double intrRate=7.8;
    SavingAccB(){
        super(9.8);//1.super for constructor
    }
    void displaySav(){
        System.out.println("child:intr:"+intrRate);
        //2.super for attribute
        System.out.println("parent class intr:"+super.intrRate);
        super.display();//3. super for method
    }
}
public class AllSuperDemoA {
    public static void main(String[] args) {
        SavingAccB s=new SavingAccB();
        s.displaySav();
    }
}
