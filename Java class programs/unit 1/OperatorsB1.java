import java.util.Scanner;

public class OperatorsB1 {
    public static void main(String[] args) {
        //arithmatic operator
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a & b");
        int a=sc.nextInt();
        int b=sc.nextInt();
        //operator overloading
        //"+": concatination
        //(+): addition
        System.out.println("a+b="+a+b);
        System.out.println("(a+b)="+(a+b));
        //H.w. -,*,/,%
    }
}
