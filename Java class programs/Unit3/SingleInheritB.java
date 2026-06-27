//Hierarchical Inheritance: A: B<->C are sibling class
class A1{//parent class
    int i=10;
    int j=20;
    void addA(){
        System.out.println("class A:"+(i+j));
    }
}
class B1 extends A1{
    int k=200;
    void addB(){
        System.out.println("B:i+j+k:"+(i+j+k));
    }
}
class C1 extends A1{
    int l=400;
    void addC(){
        System.out.println("C:(i+j+l)"+(i+j+l));
    }
}
public class SingleInheritB {
    public static void main(String[] args) {
        B1 b=new B1();
        b.i=1000;
        b.j=2000;
        b.addA();//3000+k
        A1 a=new A1();
        a.addA();//30
        C1 c=new C1();
        c.i=99;
        c.j=9;
        c.addC();//108+l
    }
}
