//overloading main() method

public class MainOverload {

    //final: will not override main() 
    public final static void main(String[] args) {
        System.out.println("Hello World");
        MainOverload mo = new MainOverload();
        mo.main();//calling non-static method
        main(99);//calling static method
    }

    public void main() {//non-static method
        System.out.println("inside main()");
    }

    public static void main(int i) {//static meth
        System.out.println("main() static:" + i);
    }
}
