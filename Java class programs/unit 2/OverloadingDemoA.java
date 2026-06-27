//Meth Overloading: add() is overloaded
//compile time polymorphism:Method Overloading
class Add_A{
    int z=20;
    void add(int a){
        System.out.println("a+z:"+(a+z));
    }
    void add(int a,int b){//overloading
        System.out.println("a+b+z:"+(a+b+z));
    }
    void add(double a,int b){//meth with same nm diff sign
        System.out.println("Double a+b+z:"+(a+b+z));
        //return a+b+z;
    }
    void add(int a,int b,int c){//overloading
        System.out.println("a+b+c+z:"+(a+b+c+z));
    }
}
public class OverloadingDemoA {
    public static void main(String[] args) {
        Add_A a=new Add_A();
        a.add(11);
        a.add(11,12);
        a.add(11.67,12);
        a.add(11,12,13);
    }//main
    void main(){
        //yes, main() can b overloaded
    }
    int main(int a){
        return a;
    }
}
