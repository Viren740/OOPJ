import java.util.Scanner;

class OutOfRange extends Exception {
    OutOfRange(String msg) {
        super(msg);
    }
}

class RangeCheck {
    void Range(int num) throws OutOfRange {
        if (num < 10 || num > 50) {
            throw new OutOfRange("Number is Out Of Range");
        }
        else{
            System.out.println("Square : " + (num*num));
        }
    }
}

public class RangeDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Enter a number : ");
            int num = sc.nextInt();

            RangeCheck r = new RangeCheck();

            r.Range(num);
        }catch(OutOfRange e){
            System.out.print("Exception : "+ e.toString());
        }

        sc.close();
    }
}
