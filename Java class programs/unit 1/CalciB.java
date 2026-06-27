//switch case:Calculator
import java.util.Scanner;
//author:SRS
public class CalciB {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //while
        System.out.print("enter char:");
        char ch=sc.next().charAt(0);
        switch(ch){
            case 'a': case 'e': case 'i': case 'o': case 'u':
            case 'A': case 'E': case 'I': case 'O': case 'U':
                System.out.println("Vowel");
                break;
            default: System.out.println("consonent");

        }
    }//main
}
