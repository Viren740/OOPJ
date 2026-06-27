//immutable:can't change & 
// mutable object: value changes
class Stud_A1{
    final int enr;//immutable attribute
    double spi;//mutable attribute
    Stud_A1(int enr){
        this.enr=enr;
    }
    void setMarks(double spi){
        this.spi=spi;
    }
    void getMarks(){
        System.out.println(enr+":Marks:"+spi);
    }
}
public class ImmutableA {
    public static void main(String[] args) {
        Stud_A1 s1=new Stud_A1(111);
        Stud_A1 s2=new Stud_A1(222);
        s1.setMarks(9.0);
        s2.setMarks(9.5);
        s1.getMarks();
        s2.getMarks();

        s1.setMarks(9.5);
        s2.setMarks(9.8);
        s1.getMarks();
        s2.getMarks();
    }
}
