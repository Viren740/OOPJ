// Accept marks in 3 subjects. Student passes only if marks ≥ 40 in all subjects. Calculate percentage and division(Use arithmetic + logical operators)

import java.util.Scanner;

public class Subject
 {

    public static void main(String[] args)
     {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of 3 subjects:");
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();

        if (s1 >= 40 && s2 >= 40 && s3 >= 40) 
            {
            int t = s1 + s2 + s3;
            float p = (t / 300.0f) * 100;
            System.out.println("Your total marks:" + t);
            System.out.println("Your percentage:" + p);
            if (p >= 60) 
            {
                System.out.println("First Division");
            } 
            else if (p >= 50) 
            {
                    System.out.println("Second Division");
            }
             else if (p >= 40) 
            {
                System.out.println("Third Division");
            }
        } 
        else 
        {
            System.out.println("You are Failed");
        }
    }
}
