//Static Variable
class Acc_A{
    int acc_no;
    double balance;
    static String bankNm;//common among acc_holder
    Acc_A(int acc_no,double balance){
        this.acc_no=acc_no;
        this.balance=balance;
       //this.bankNm=bankNm;
    }
    void disp(){
        System.out.println(acc_no+":"+balance+":"+bankNm);
    }
}
public class StaticVarDemoA {
    public static void main(String[] args) {
        Acc_A a1=new Acc_A(111,5000);
        //a1.bankNm="DU";//wrong way to access Static
        Acc_A.bankNm="DU";//classnm.static_var
        a1.disp();
        Acc_A a2=new Acc_A(222,7000);
        Acc_A.bankNm="DU_ICICI";
        
        a1.disp();
        a2.disp();
    }
}
