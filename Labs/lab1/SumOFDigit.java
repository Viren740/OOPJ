import java.util.Scanner;

public class SumOFDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        int temp;
        int sum = 0;
        while (n != 0)
             {
            temp = n % 10;
            n = n / 10;
            sum = sum + temp;

        }
        System.out.println("The sum of digits is: " + sum);
    }
}
