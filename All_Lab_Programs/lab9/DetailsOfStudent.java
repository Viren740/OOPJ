import java.util.Scanner;

class Student{
    int id_no;
    int no_of_subjects_registered;
    String[] subject_code;
    int[] subject_credits;
    char[] grade_obtained;
    double spi;

    public Student(int id_no, int no_of_subjects_registered, String[] subject_code, int[] subject_credits, char[] grade_obtained){
        this.id_no = id_no;
        this.no_of_subjects_registered = no_of_subjects_registered;
        this.subject_code = subject_code;
        this.subject_credits = subject_credits;
        this.grade_obtained = grade_obtained;
        this.spi = calculateSPI();
    }

    double calculateSPI(){
        int total_Points = 0;
        int total_Credits = 0;

        for(int i=0; i< this.grade_obtained.length; i++){
            total_Points += grade_point(this.grade_obtained[i]) * this.subject_credits[i];
            total_Credits += this.subject_credits[i];
        }

        return total_Credits == 0 ? 0 : (double) total_Points/total_Credits;
    }

    int grade_point(char grade){
        switch (grade) {
            case 'A' : return 10;
            case 'B' : return 8;
            case 'C' : return 6;
            case 'D' : return 4;
            case 'E' : return 2;
            case 'F' : return 0;

            default : return 0;
        }
    }
    void disp(){
        System.out.println("id : "+id_no);
        System.out.println("Spi : "+spi);
    }
}
public class DetailsOfStudent{
    public static void main(String [] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students : ");
        int size = sc.nextInt();

        Student[] arr = new Student[size];

        for(int i=0; i<arr.length; i++){
            System.out.print("enter Student "+ (i+1) +" ID : ");
            int id = sc.nextInt();

            System.out.print("Enter Total Number of Subject : ");
            int no = sc.nextInt();

            String[] subject_code = new String[no];
            int[] subject_credits = new int[no];
            char[] grade_obtained = new char[no];

            for(int j=0; j<no; j++){
                System.out.print("enter subject code "+(j+1)+" : ");
                subject_code[j] = sc.next();

                System.out.print("enter subject credit "+(j+1)+" : ");
                subject_credits[j] = sc.nextInt();

                System.out.print("Enter grade obtained : ");
                grade_obtained[j] = sc.next().toUpperCase().charAt(0);
            }
            arr[i] = new Student(id, no, subject_code, subject_credits, grade_obtained);
        }

        for(int i=0 ; i<size ; i++){
            arr[i].disp();
        }

        sc.close();
    }
}