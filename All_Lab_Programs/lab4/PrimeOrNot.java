import java.util.Scanner;

public class PrimeOrNot {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number : ");
        int n = sc.nextInt();

        int a = Prime(n);

        if(a == 0){
            System.out.println(n+" is prime");
        }
        else{
            System.out.println(n+" is not prime");
        }

        sc.close();
    }
    public static int Prime(int a){
        int flag = 0;
        for(int i=2 ; i<a ; i++){
            if((a % i) == 0){
                flag = 1;
                break;
            }
        }
        return flag;
    }
}
