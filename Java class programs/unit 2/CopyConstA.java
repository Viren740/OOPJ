class Student_A{
    int enr;
    int b_code;
    String uniNm;
    //call by value
    Student_A(int enr,int b_code,String uniNm){
        this.enr=enr;
        this.b_code=b_code;
        this.uniNm=uniNm;
    }
    //call by refernce(object)
    Student_A(Student_A s){//s=enr,bcode & uninm
        this.enr=s.enr;
        this.b_code=s.b_code;
        this.uniNm=s.uniNm;
    }
    void getter(){
        System.out.println(enr+":"+b_code+":"+uniNm);
    }
}
public class CopyConstA {
    public static void main(String[] args) {
        Student_A s1=new Student_A(111,23,"DU");
        Student_A s2=new Student_A(s1);//copy constructor
        s1.getter();
        s2.getter();
    }
}
