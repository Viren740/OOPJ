interface A{
    int a=1;
    void displayA();
}
interface A1 extends A{
    int b=2;
    void displayB();
}
interface A2 extends A{
    int c=3;
    void displayC();
}
interface A12 extends A1,A2{
    int d=4;
    void displayD();
}
class B implements A12{

    @Override
    public void displayB() {
        System.out.println("A1 constant : "+b);
    }

    @Override
    public void displayA() {
        System.out.println("A constant : "+a);
    }

    @Override
    public void displayC() {
        System.out.println("A2 constant : "+c);
    }

    @Override
    public void displayD() {
        System.out.println("A12 constant : "+d);
    }

}
public class InterfaceDemo {
    public static void main(String[] args) {
        B obj = new B();

        obj.displayA();
        obj.displayB();
        obj.displayC();
        obj.displayD();
    }
}
