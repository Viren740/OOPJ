abstract class Vegetable{
    String colour;

    public abstract String toString();
}
class Potato extends Vegetable{
    Potato(){
        colour = "Brown";
    }

    @Override
    public String toString() {
        return "Potato is of "+colour+" colour"; 
    }
}
class Brinjal extends Vegetable{
    Brinjal(){
        colour = "Purple";
    }

    @Override
    public String toString() {
        return "Potato is of "+colour+" colour"; 
    }
}
class Tomato extends Vegetable{
    Tomato(){
        colour = "Red";
    }

    @Override
    public String toString() {
        return "Potato is of "+colour+" colour"; 
    }
}
public class VegetableDemo {
    public static void main(String[] args) {
        
        Vegetable v1 = new Potato();
        Vegetable v2 = new Brinjal();
        Vegetable v3 = new Tomato();

        System.out.println(v1.toString());
        System.out.println(v2.toString());
        System.out.println(v3.toString());

    }
}
