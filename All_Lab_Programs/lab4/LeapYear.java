import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter year : ");
        int yr = sc.nextInt();

        int n = Leap(yr);

        if(n == 1){
            System.out.println(yr+" is Leap year");
        }
        else
            System.out.println(yr+" is not Leap year");
        sc.close();
    }
    public static int Leap(int y){
        int x = 0;
        if((((y%100)!=0) && ((y%4)==0)) || ((y%400)==0)){
            x = 1;
        }
        return x;
    }
}
