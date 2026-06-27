

interface Transport {
    void deliver();
}

abstract class Animal {
     abstract void eat();
}

class Tiger extends Animal {
   
    public void eat() {
        System.out.println("Tiger eats meat.");
    }
}

class Camel extends Animal implements Transport {
   
    public void eat() {
        System.out.println("Camel eats grass.");
    }

   
    public void deliver() {
        System.out.println("Camel is delivering goods.");
    }
}

class Deer extends Animal {
   
    public void eat() {
        System.out.println("Deer eats leaves.");
    }
}

class Donkey extends Animal implements Transport {
   
    public void eat() {
        System.out.println("Donkey eats hay.");
    }

   
    public void deliver() {
        System.out.println("Donkey is delivering goods.");
    }
}

class AnimalTransportTest {
    public static void main(String[] args) {
        Tiger tiger = new Tiger();
        Camel camel = new Camel();
        Deer deer = new Deer();
        Donkey donkey = new Donkey();
        tiger.eat();
        camel.eat();
        camel.deliver();
        deer.eat();
        donkey.eat();
        donkey.deliver();
    }
}
