//2. super for attribute(variable)
class GP{
    int i=999;
}
class A21 extends GP{
    int i=10;
}
class B21 extends A21{
    int i=99;
    void getter(){
        System.out.println("i="+i);
        System.out.println("this.i="+this.i);
        //super refers to immediate parent class
        System.out.println("super.i="+super.i);
        //H.w print 999 of GP class
    }
}
public class SuperAttributteB {
    public static void main(String[] args) {
        B21 b=new B21();
        b.getter();
    }
}
