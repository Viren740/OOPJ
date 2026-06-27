import java.util.Scanner;

interface Playable{
    void play();
}
class Football implements Playable{

    @Override
    public void play() {
        System.out.println("They play Football");
    }

}
class Vollyball implements Playable{

    @Override
    public void play() {
        System.out.println("They play Vollyball");
    }

}
class Basketball implements Playable{

    @Override
    public void play() {
        System.out.println("They play Basketball");
    }

}
public class GameDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Playable p;

        System.out.print("Enter the game you want to play(Football / Vollyball / Basketball) : ");
        String choice = sc.nextLine();

        if(choice.equalsIgnoreCase("football")){
            p = new Football();
        }
        else if(choice.equalsIgnoreCase("vollyball")){
            p = new Vollyball();
        }
        else if(choice.equalsIgnoreCase("basketball")){
            p = new Basketball();
        }
        else{
            System.out.println("invalid choice !");
            sc.close();
            return;
        }

        p.play();

        sc.close();
    }
}
