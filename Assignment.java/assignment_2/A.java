
public class A {

    public static void main(String[] args) {

        System.out.println("1=>");
        int a = 6;
        int b = ++a * a++ - --a + a--;
        System.out.println(a + " " + b);
        System.out.println();
        System.out.println();

        System.out.println("2=>");
        int p = 5;
        int q = ++p + p++ + --p + p--;
        System.out.println(p + " " + q);
    }
}
