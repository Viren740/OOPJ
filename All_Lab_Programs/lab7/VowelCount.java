import java.util.Scanner;

class Sentence{
    
    int vowelA = 0;
    int vowelE = 0;
    int vowelI = 0;
    int vowelO = 0;
    int vowelU = 0;
    
    public void printVowel() {
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.println("enter sentence : ");
            String s = sc.nextLine();
            if(s.equals("quit")){
                break;
            }
            else{
                for(int i=0 ; i<s.length() ; i++){
                    if(s.charAt(i) == 'a' || s.charAt(i) == 'A'){
                        vowelA++;
                    }
                    else if(s.charAt(i) == 'e' || s.charAt(i) == 'E'){
                        vowelE++;
                    }
                    else if(s.charAt(i) == 'i' || s.charAt(i) == 'I'){
                        vowelI++;
                    }
                    else if(s.charAt(i) == 'o' || s.charAt(i) == 'O'){
                        vowelO++;
                    }
                    else if(s.charAt(i) == 'u' || s.charAt(i) == 'U'){
                        vowelU++;
                    }
                }
            }
        }
        System.out.println("number of A are : "+vowelA);
        System.out.println("number of E are : "+vowelE);
        System.out.println("number of I are : "+vowelI);
        System.out.println("number of O are : "+vowelO);
        System.out.println("number of U are : "+vowelU);

        sc.close();
    }
}
public class VowelCount {
    public static void main(String[] args) {
        Sentence s1 = new Sentence();
        s1.printVowel();
    }
}
