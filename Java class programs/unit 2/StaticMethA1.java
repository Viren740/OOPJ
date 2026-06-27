class Calculate{
    void multi(int a,int b){//non-static meth outside class
        System.out.println("a*b:"+(a*b));
    }
    static void div(int a,int b){
        System.out.println("a/b:"+(a/b));
    }
}
public class StaticMethA1 {
    public static void main(String[] args) {
        // StaticMethA1 s=new StaticMethA1();
        // s.add(20,10);
        new StaticMethA1().add(20,10);//call non-static meth
        sub(20,10);//call static meth within class
        //calling non-static meth of another class
        // Calculate c=new Calculate();
        // c.multi(20,10);
        new Calculate().multi(20,10);
        Calculate.div(20,10);//static meth is called... 
        //through class reference
    }
    //non-static meth
    void add(int a,int b){
        System.out.println("a+b:"+(a+b));
    }
    //static meth
    static void sub(int a,int b){
        System.out.println("a-b:"+(a-b));
    }
}
