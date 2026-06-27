/*
A power company charges:
₹5 per unit for first 100 units
₹7 per unit for next 100 units
₹10 per unit beyond 200 units
Write a Java program to calculate the total electricity bill using arithmetic operators
 */

import java.util.Scanner;

public class Electricity{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Unit of You Have to use : ");
        int u = sc.nextInt();
        int b = 0;
        if (u <= 100)
            {
                b = u * 5;
            }
         else if (u >= 100 && u <= 200)
            {
                 b = (100 * 5) + (u - 100) * 7;
            }
         else if (u >= 200)
            {
                b = (100 * 5) + (100 * 7) + (u - 200) * 10;
            }
            System.err.println("Your Total Bill is : " +b);

    }
}
