
import java.util.Scanner;

public class automorphic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        int temp = n;
        int dig = 0;

        int sq = n * n;
        while (temp > 0) 
        {
            dig++;
            temp = temp / 10;
        }


        int pow = 1;

        for (int i = 0; i < dig; i++) 
        {
            pow = pow * 10;
        }


        int ld = sq % pow;
       
        if (ld == n) 
        {
            System.out.println("Number is automorphic");
        } else 
        {
            System.out.println("Number is not automorphic");
        }

    }
}