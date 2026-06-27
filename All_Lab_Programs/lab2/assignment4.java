import java.util.Scanner;
public class assignment4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 1st number : ");
        int i = sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int j = sc.nextInt();

        System.out.println("Before swapping : a = "+i+" b = "+j);

        i = i^j;
        j = i^j;
        i = i^j;

       System.out.println("After swapping : a = "+i+" b = "+j);
       
        sc.close();
    }
}

