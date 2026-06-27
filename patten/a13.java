import java.util.Scanner;

public class a13 {
    public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
        System.out.println("ENter the number of row :");
        int a = sc.nextInt();
     
        for(int i=0;i<=a;i++)
        {
                for(int j=a-i;j>=1;j--)
        {
           System.out.print("*");
        
        }
          System.out.println();
        }
      
    }

}
