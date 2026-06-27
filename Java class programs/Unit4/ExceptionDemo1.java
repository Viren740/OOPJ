//using try,catch & finally-always execute
import java.util.Scanner;
public class ExceptionDemo1 {
    public static void main(String[] args) {
        //int a=10,b=5;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a & b");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Welcome to DU");
        try{
            int ans=a/b;
            System.out.println("ans:"+ans);

        }catch(Exception e){
            System.out.println("can't div num by zero!"+e.toString());
        }
        finally{
            int ans1=a/b;
            System.out.println("finally always executes!"+ans1);
        }     
        System.out.println("Thanks for the visit.");
    }
}
