abstract class Vegetable{
    String color;
    Vegetable(String color)
    {
        this.color = color;
    }
    public String dispcol()
    {
        return color;
    }
}
class Potato extends Vegetable
{
    Potato(String color)
    {
        super(color);
    }
    public String dispcol()
    {
        return "Potato color is " + color;
    }
}
class Brinjal extends Vegetable
{
    Brinjal(String color)
    {
        super(color);
    }
    public String dispcol()
    {
        return "Brinjal color is " + color;
    }
}
class Tomato extends Vegetable
{
    Tomato(String color)
    {
        super(color);
    }

    public String dispcol()
    {
        return "Tomato color is " + color;
    }
}
class VegDemo
{
    public static void main(String args[])
    {
        Potato p = new Potato("Yellow");
        Brinjal b = new Brinjal("Purple");
        Tomato t = new Tomato("Red");
        System.out.println(p);
        System.out.println(b);
        System.out.println(t);
    }
}