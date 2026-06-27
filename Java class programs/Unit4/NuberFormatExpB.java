import java.util.InputMismatchException;
import java.util.Scanner;

public class NuberFormatExpB {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter String:");//123
        try{
            String s=sc.next();
            int a=Integer.parseInt(s);//conv string to num
        }
        catch(NumberFormatException nf){
            System.out.println("Number Format EXP!:"+nf.toString());
        }
        catch(InputMismatchException ie){
            System.out.println("in Catch:"+ie.toString());
        }
        catch(Exception e){
            System.out.println("Gen catch!"+e.toString());
        }
        finally
        {
            System.out.println("ALways aExicute !");
        }
            
    }
}
