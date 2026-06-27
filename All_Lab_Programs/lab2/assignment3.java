import java.util.Scanner;
public class assignment3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the bill amount : ");
        int b = sc.nextInt();
        double bill;
        double fbill;

        if(b >= 5000){
            bill = b - (b * 0.2);
        }
        else if(b >= 3000){
            bill = b - (b * 0.1);
        }
        else{
            bill = b;
        }
        fbill = bill + (bill*0.05);
        System.out.println("Final Bill is : "+fbill);
        
        sc.close();
    }
}
