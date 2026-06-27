import java.util.Scanner;
public class ScannerClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter byte : ");
        byte b = sc.nextByte();
        System.out.print("enter Short : ");
        short s = sc.nextShort();
        System.out.print("enter short : ");
        int i = sc.nextInt();
        System.out.print("enter long : ");
        long l = sc.nextLong();
        System.out.print("enter float : ");
        float f = sc.nextFloat();
        System.out.print("enter double : ");
        double d = sc.nextDouble();
        System.out.print("enter String : ");
        String st = sc.next();
        sc.nextLine();
        System.out.print("enter sentence : ");
        String ss = sc.nextLine();

        System.out.println("byte : "+b);
        System.out.println("short : "+s);
        System.out.println("int : "+i);
        System.out.println("long : "+l);
        System.out.println("float : "+f);
        System.out.println("double : "+d);
        System.out.println("string : "+st);
        System.out.println("sentence : "+ss);

        sc.close();
    }
}
