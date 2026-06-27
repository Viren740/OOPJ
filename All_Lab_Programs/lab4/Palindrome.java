import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number : ");
        int n = sc.nextInt();

        Pali(n);

        sc.close();
    }
    public static void Pali(int m){
        int x;
        int n=0;
        int temp = m;

        for(; temp!=0 ;){
            x = temp%10;
            temp = temp/10;
            n = (n*10) + x;
        }
        if(n == m){
            System.out.println(m+" is palindrome");
        }
        else{
            System.out.println(m+" is not palindrome");
        }
    }
}
