import java.util.Scanner;
public class ChooseOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("enter 1st number : ");
        int i = sc.nextInt();

        System.out.print("enter 2st number : ");
        int j = sc.nextInt();

        System.out.print("enter operator : ");
        String s = sc.next();
        char c = s.charAt(0);

        switch(c){
            case '+':
                System.out.println("sum of numbers is : "+(i+j));
                break;

            case '-':
                System.out.println("sum of numbers is : "+(i-j));
                break;

            case '*':
                System.out.println("sum of numbers is : "+(i*j));
                break;

            case '/':
                System.out.println("sum of numbers is : "+(i/j));
                break;

            case '%':
                System.out.println("sum of numbers is : "+(i%j));
                break;

            default:
                System.out.println("Invalid operator");
        }
        sc.close();
    }
}
