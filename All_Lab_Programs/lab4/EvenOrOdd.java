import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number : ");
        int n = sc.nextInt();

        int a = EvenOrOdds(n);
        
        if(a == 1){
            System.out.println(n+" is even");
        }
        else{
            System.out.println(n+" is odd");
        }
        sc.close();
    }
    public static int EvenOrOdds(int b){
        if((b & 1) == 0){
            return 1;
        }
        else{
            return 0;
        }
    }
}
