final class StudentDU_B{
    final int enroll=111;//constant in C
    final void dispResult(){//can't be overriden
        System.out.println("disp result");
    }
}
class BtechDU extends StudentDU_B{//final class can't b extended
    void changeEnroll(){
        enroll=222;//Error! can't change final value
    }
    void dispResult(){//final() can't be overriden
        System.out.println("disp result");
    }
}
public class FinalDemoB {
    public static void main(String[] args) {
        
    }
}
