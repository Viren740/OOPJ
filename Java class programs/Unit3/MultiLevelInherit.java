//Multilevel Inheritance: Grandparent:Parent:childn class
class GP1{
    int i=10;
}
class P1 extends GP1{
    int i=200;
    void dispP(){
        System.out.println("Parent:"+(i+j));
    }
}
class Uncle extends GP1{
    int j=200;
    void dispP(){
        System.out.println("Parent:"+(i+j));
    }
}
class Ch1 extends P1{
    int k=3000;
    void dispC(){
        System.out.println("child class:"+(i+j+k));
    }
}
public class MultiLevelInherit {
    public static void main(String[] args) {
        Ch1 ch1=new Ch1();
        ch1.i=5000;
        ch1.dispP();
        ch1.dispC();
    }
}
