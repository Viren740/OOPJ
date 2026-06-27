import java.util.Scanner;
public class LargestByTernary {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("enter num : ");
        int a = sc.nextInt();
        System.out.print("enter num : ");
        int b = sc.nextInt();
        System.out.print("enter num : ");
        int c = sc.nextInt();

        int max = (a>b)?((a>c)?(a):(c)):((b>c)?(b):(c));

        System.out.println("Largest is : "+max);

        sc.close();
    }
}
