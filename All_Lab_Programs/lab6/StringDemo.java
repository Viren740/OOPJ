import java.util.Scanner;

public class StringDemo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("enter a String : ");
        String s = sc.nextLine();

        int len = s.length();
        System.out.println("Length of string is : "+len);

        System.out.println("Second half of the string is : ");
        for(int i=len/2 ; i<len ; i++){
            System.out.print(s.charAt(i));
        }
        sc.close();
    }
}
