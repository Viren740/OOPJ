import java.util.Scanner;
public class Sum {
    public static void main(String[] args) {
        int i = Integer.parseInt(args[0]);
        int j = Integer.parseInt(args[1]);

        System.out.println("i + j : "+(i+j));

        Scanner sc = new Scanner(System.in);

        System.out.print("enter number : ");
        int x = sc.nextInt();
        System.out.print("enter number : ");
        int y = sc.nextInt();
        System.out.println("x + y : "+(x+y));

        sc.close();
    }
}
