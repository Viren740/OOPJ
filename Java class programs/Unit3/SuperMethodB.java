//3. super for method
class A31{
    void meth1(){
        System.out.println("Parent: meth1");
    }
}
class B31 extends A31{
    void meth2(){        
        System.out.println("Child: meth2");
        super.meth1();
    }
}
public class SuperMethodB {
    public static void main(String[] args) {
        B31 b=new B31();
        b.meth2();
    }
}
