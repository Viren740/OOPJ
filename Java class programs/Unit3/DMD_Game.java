import java.util.Scanner;
//run-time polymorphism
class GameB{
    void displayDMD(){
        System.out.println("Parent:Play Game");
    }
}
class CricketB extends GameB{
    void displayDMD(){
        System.out.println("ch1:Sanju samson plays cricket");
    }
}
class ChessB extends GameB{
    void displayDMD(){
        System.out.println("ch2:D Gukesh plays chess");
    }
}
class TennisB extends GameB{
    void displayDMD(){
        System.out.println("ch3:Leander paes plays tennis");
    }
}
public class DMD_Game {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        CricketB c=new CricketB();
        ChessB ch=new ChessB();
        TennisB t=new TennisB();
        GameB z=new GameB();
        System.out.print("Enter game(cr/ch/tn):");
        String choice=sc.next();
        if(choice.equals("cr")){
            z=c;
        }
        else if(choice.equals("ch")){
            z=ch;
        }
        else if(choice.equals("tn")){
            z=t;
        }
        z.displayDMD();
    }
}
