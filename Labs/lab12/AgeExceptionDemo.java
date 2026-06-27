
import java.util.Scanner;
class AgeException extends Exception 
{
    public AgeException(String msg)
    {
        super(msg);
    }
}
public class AgeExceptionDemo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age : ");
        int age = sc.nextInt();
       try 
       {
            if(age<18)
        {
            throw new IllegalArgumentException("invelid");
        }
        else{
            System.out.println("your vote id is velid");
        }
       } catch (Exception e) {
        System.out.println("catch exp"+e.getMessage());
       }
    }
}
