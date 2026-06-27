
interface AB {
    int i = 1;
    void meth1();
}

interface A1 extends AB {

    int j = 2;
    void meth2();
}

interface A2 extends AB {
    int k = 3;
    void meth3();
}

interface A12 extends A1, A2 {
    int l = 4;

    void meth4();
}

class B implements A12 {
    public void meth1(){
        System.out.println("int I :"+i);
    }

    
    public void meth2() {
      System.out.println("int J :"+j);
    }

    
    public void meth3() {
            System.out.println("int k :"+k);

    }

    
    public void meth4() {
             System.out.println("int l :"+l);

    }
}
public class A{
    public static void main(String[] args) {
        B obj = new B();
        obj.meth1();
        obj.meth2();
        obj.meth3();
        obj.meth4();

    }
}
