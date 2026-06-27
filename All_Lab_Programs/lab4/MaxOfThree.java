import java.util.Scanner;

public class MaxOfThree {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 1st number : ");
        int n1 = sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int n2 = sc.nextInt();
        System.out.print("Enter 3rd number : ");
        int n3 = sc.nextInt();

        int maximum = Max(n1, n2, n3);

        System.out.println("Maximum from the three is : "+maximum);

        sc.close();
    }
    public static int Max(int a, int b, int c){
        int max = (a>b)?((a>c)?(a):(c)):((b>c)?(b):(c));
        return max;
    }
}
