//static var & method
class StaticStuA{
    String name;
    String branch;
    static int tot_admission;//static variable
    StaticStuA(String name,String branch){
        this.name=name;
        this.branch=branch;
        tot_admission++;//static var
    }
    static void getter(){//static meth
        //name="def";
        //System.out.println(name);//can't refer non-static value
        System.out.println("total stu took admission:"+tot_admission);//this.
    }

}
public class StaticAppStudA {
    public static void main(String[] args) {
        StaticStuA stud1=new StaticStuA("abc","ce");
        StaticStuA stud2=new StaticStuA("pqr","me");
        StaticStuA stud3=new StaticStuA("xyz","mba");
        StaticStuA stud4=new StaticStuA("xyz","ce");
        StaticStuA.getter();
    }
    static{
        //static block
        //initialize static variable
        
        StaticStuA.tot_admission=0;
        StaticStuA.getter();//call static meth
        System.out.println("static blk-1");
    }
}
