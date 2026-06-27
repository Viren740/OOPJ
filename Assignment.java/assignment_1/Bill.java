
/*
Write a java program to compute shopping bill
Discount rules:
• Bill ≥ ₹5000 → 20% discount
• Bill ≥ ₹3000 → 10% discount
Add 5%GST to final bill amount.
Calculate final payable amount.
 */

import java.util.Scanner;

public class Bill 
{

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the bill amount:");
        float b = sc.nextFloat();
        float dis = 0;
        if (b >= 5000) 
        {
            dis = (20 * b) / 100;
        }
        else if (b >= 3000) 
        {
            dis = (10 * b) / 100;
        }
        float fb = b - dis;
        float gst = (5 * fb) / 100;
        float payable = fb + gst;
        System.out.println("Final Payable Amount is: " + payable);
    }
}
