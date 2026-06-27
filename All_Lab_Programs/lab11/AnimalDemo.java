interface Transport{
    void deliver();
}
abstract class Animal{
    
}
class Tiger extends Animal{

}
class Camel extends Animal implements Transport{

    @Override
    public void deliver() {
        System.out.println("Camel Deliver");
    }
    
}
class Deer extends Animal{

}
class Donkey extends Animal implements Transport{

    @Override
    public void deliver() {
       System.out.println("Donkey Deliver");
    }
    
}
public class AnimalDemo {
    public static void main(String[] args) {
        Animal []a = new Animal[4];
        a[0] = new Tiger();
        a[1] = new Camel();
        a[2] = new Deer();
        a[3] = new Donkey();

        for(int i=0; i<4 ; i++){
            if(a[i] instanceof Transport){
                ((Transport)a[i]).deliver();
            }
        }
    }
}
