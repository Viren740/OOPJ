class A {
    void disp() {
        System.out.println("Class A");
    }
}

class B extends A {
   
    void disp() {
        System.out.println("Class B");

    }
}

class C extends A {
   
    void disp() {
        System.out.println("Class C");
    }
}

public class Adddemo {
    public static void main(String[] args) {
        A a = new A();
        a.disp();
        A b = new B();
        b.disp();
        A c = new C();
        c.disp();
    }

}