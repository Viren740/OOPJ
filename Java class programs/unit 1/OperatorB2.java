//scan Basic salary from user
// HRA 20%, DA:10%
//calculate Gross salary
//H.W: TA=18%, professional Tax=1000/-

import java.util.Scanner;
public class OperatorB2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter basic sal:");
        double basic=sc.nextDouble();
        double HRA=basic*0.2;
        double DA=basic*0.1;
        System.out.println("Gross sal:"+(basic+HRA+DA));

    }
}
