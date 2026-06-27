//1. super for calling constructor
class A_parent{ 
    A_parent(){
        System.out.println("A_parent()");
    }
    A_parent(int i){
        System.out.println("parent(int i):"+i);
    }
}
class B_child extends A_parent{
    B_child(){
        //super();
        super(99);
        System.out.println("B_child()");
    }
}
public class SuperDemoConstructorB {
    public static void main(String[] args) {
        B_child b1=new B_child();
    }
}
