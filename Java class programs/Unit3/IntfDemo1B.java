//Interface implementation
interface IntfB1{//pure abstrction
    int a=10;//implicitly static & final
    void meth1();//all meth are implictly Abstract
    void meth2();
    void meth3(int a);    
}
interface IntfB2{
    void meth4();
}
class A extends parentclass implements B,C{ }


class Intfimpl_b implements IntfB1,IntfB2{

    public void meth1() {
        System.out.println("inside meth1() a:"+a);
    }   
    public void meth2() {
         System.out.println("inside meth2()");
    }
    public void meth3(int a) {
         System.out.println("inside meth3() a="+a);
    }
    public void meth4() {
         System.out.println("inside meth4()");
    }
}
public class IntfDemo1B {
    public static void main(String[] args) {
        //IntfB1 ib=new IntfB1();//Err: can't create obj
        Intfimpl_b cl=new Intfimpl_b();
        IntfB1 cl1=new Intfimpl_b();//dmd IntfB1
        cl.meth1();
        cl.meth2();
        cl1.meth3(99);
        cl.meth4();
    }
}
