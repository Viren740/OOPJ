import java.net.Socket;
import java.util.Scanner;
public class ConsonantOrVowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter character : ");
        String s = sc.next();
        char c = s.charAt(0);

        if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U'){
            System.out.println("Vowel");
        }
        else{
            System.out.println("Consonant");
        }
    
        sc.close();
    }
}
