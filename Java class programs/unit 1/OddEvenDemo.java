import java.util.Scanner;

public class OddEvenDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a num:");
        int n=sc.nextInt();
        OddEvenDemo oe=new OddEvenDemo();
        oe.odd_even(n);  
        oe.bit_oddEven(n);      
    }//main()
    void odd_even(int n){
        if(n%2==0){
            System.out.println(n+": is even");
        }
        else{
            System.out.println(n+": is odd");
        }
    }//meth1()
    void bit_oddEven(int n){
        if((n&1)==0){
            System.out.println(n+": bit even");
        }
        else{
            System.out.println(n+":bit odd");
        }
    }
}
