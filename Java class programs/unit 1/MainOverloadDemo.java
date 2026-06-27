//can we overload main()?
public class MainOverloadDemo {
    public final static void main(String[] args) {
        System.out.println("PSVM:main()");
        //declare object
        MainOverloadDemo md=new MainOverloadDemo();
        //new:keyword that allocates memory
        md.main();//requires obj ref       
        main(99); //calling static method
    }
    void main(){//overloading
        //non-static method
        System.out.println("void main()");
    }
    static void main(int a){//static
        System.out.println("main() a="+a);
    }
}
