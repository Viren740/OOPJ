//nested class: static
class OuterA{
    static int out_a=10;
    static private int out_b=55;
    void outerMeth(){
        System.out.println("out_a:"+out_a);
        //NestedA n=new NestedA();
        //n.inMeth();
    }
    static class NestedA{//anonymous inner class
        int in_a=20;
        void inMeth(){
            //can access private member of outer class
            System.out.println("InMeth():"+(in_a+out_a+out_b));
        }
    }}
public class NestingDemoMain {
    public static void main(String[] args) {
        OuterA o=new OuterA();
        o.outerMeth();
        //NestedA n=new NestedA();//Error:unknown class
        OuterA.NestedA on=new OuterA.NestedA();
        on.inMeth();
    }
}
