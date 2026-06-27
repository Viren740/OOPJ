class base{

    String s = "hello";

    base(){
        System.out.println("this is parent class constructor");
    }

    void displayMeth(){
        System.out.println("this is method of parent class");
    }

}
class derived extends base{
    
    void displayMeth(){
        System.out.println("this is super variable : "+super.s);
        super.displayMeth();
    }

    derived(){
        super();
    }

}
public class SuperDemo {
    public static void main(String[] args) {
        
        derived d = new derived();
        d.displayMeth();

    }
}
