//Throw Clause: explicitly throw an exception

import java.util.Scanner;
public class ThrowDemoB {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter age:");
        int age=sc.nextInt();
        if(age<18){
            //not eligible to vote
            throw new IllegalArgumentException("Invalid Age!");
        }
        else{
            System.out.println("your Voter ID is valid");
        }
    }
}
