
import java.util.Scanner;

public class a1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.println("ENter the number of row :");
        int a = sc.nextInt();
        for (int i = 0; i < a; i++) 
            {
            for (int j = 0; j < a; j++) 
                {
                if(i == 0 || i == a - 1 || j == 0 || j == a - 1) 
                {
                    System.out.print("*");
                }
                 else
                {
                    System.out.print(" ");
                }
            }
            System.out.println("");
        }
    }
}
