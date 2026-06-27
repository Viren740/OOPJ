import java.util.Scanner;

class Details{
    String name;
    int rollno;
    double spi;
    String course;

    void setter(String n, int rn, double s, String c){
        name = n;
        rollno = rn;
        spi = s;
        course = c;
    }

    void getter(){
        System.out.println("Name : "+name);
        System.out.println("Roll No. : "+rollno);
        System.out.println("SPI : "+spi);
        System.out.println("Course : "+course);
    }
}
public class StudentDetails{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        Details d1 = new Details();
        Details d2 = new Details();
        Details d3 = new Details();

        System.out.println("Enter Details for Student 1 : ");        
        d1.setter(sc.next(), sc.nextInt(), sc.nextDouble(), sc.next());
        System.out.println("Enter Details for Student 2 : ");
        d2.setter(sc.next(), sc.nextInt(), sc.nextDouble(), sc.next());
        System.out.println("Enter Details for Student 3 : ");
        d3.setter(sc.next(), sc.nextInt(), sc.nextDouble(), sc.next());

        System.out.println("\nDetails of Student 1 : ");
        d1.getter();
        System.out.println("\nDetails of Student 2 : ");
        d2.getter();
        System.out.println("\nDetails of Student 3 : ");
        d3.getter();

        sc.close();
    }
}