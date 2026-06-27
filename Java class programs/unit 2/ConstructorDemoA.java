class StudentA{
    int enr;
    //no-argument constructor
    StudentA(){//purpose: initialized class object
        //constructor
        //calls only once in life of an object
        //when: upon crastion of an object
        enr=111;
        System.out.println("inside constructor enr="+enr);
    }
}
public class ConstructorDemoA {
    public static void main(String[] args) {
        StudentA sa1=new StudentA();
        //className Object=new Constructor();
         StudentA sa2=new StudentA();
        
    }
}
