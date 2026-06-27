//1.Inheritance
//2.Method overriding
//3. DMD
class DMD2_A{
    void getter(){
        System.out.println("Parent:DMD2_A");
    }
}
class DMD2_B extends DMD2_A{
    void getter(){
        System.out.println("Child1:DMD2_B");
    }
}
class DMD2_C extends DMD2_A{
    void getter(){
        System.out.println("Child2:DMD2_C");
    }
}
public class DMD1_B {
    public static void main(String[] args) {
        DMD2_A p=new DMD2_A();//parent handle
        DMD2_B ch1=new DMD2_B();//child 1
        DMD2_C ch2=new DMD2_C();
        DMD2_A z;//magic handle
        z=ch1;
        z.getter();
        z=ch2;
        z.getter();
    }
}
