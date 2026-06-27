class Stud_A{
    int enr;
    String name;
    String uninm;
    Stud_A(int e,String n){//constructor
        //similar to setter
        System.out.println("Welcome to DU");
        enr=e;//111
        name=n;//jay
        uninm="Darshan University";
    }
    int getter(){//method
        System.out.println(enr+":"+name+":"+uninm);
        return this.enr;
    }
}
public class ParamConstructA {//main
    public static void main(String[] args) {
        Stud_A s1=new Stud_A(111,"jay");
        Stud_A s2=new Stud_A(222,"pooja");
        Stud_A s3=new Stud_A(333,"mansi");
        s1.getter();
        s2.getter();
        s3.getter();
    }
    
}
