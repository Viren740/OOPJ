import java.util.Scanner;

public class TryCatchDemo{
    public static void main (String []args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a and b : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int []arr = {1,2,3,7};

        try{
            int ans = a/b;
            System.out.println("Ans : "+ans);
            System.out.println("Array : "+arr[4]);
        }catch(ArithmeticException e){
            System.out.println("Arithematic Exception : "+ e.toString());
        }
        catch(ArrayIndexOutOfBoundsException ae){
            System.out.println("Array out of index exception :"+ ae.toString());
        }

        sc.close();
    }
}