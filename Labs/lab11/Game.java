interface playable {
    void play();

}

class football implements playable {
    public void play() {
        System.out.println("Play football");
    }
}

class vollyball implements playable {
    public void play()
    {
        System.out.println("Play vollyball");
    }
}

class basketball implements playable {
public void play()
    {
        System.out.println("Play basketball");
    }
}
public class Game{

    public static void main(String[] args) {
        playable football = new football();
        playable vollyball = new vollyball(); 
        playable basketball = new basketball();
        football.play();
        vollyball.play();
        basketball.play();;
    }
}