public class NumberDemo {
    public static void main(String[] args) {
        try {
            int n1 = Integer.parseInt(args[0]);
            int n2 = Integer.parseInt(args[1]);

            int ans = n1 / n2;

            System.out.println("Answer : " + ans);
        } catch (NumberFormatException e) {
            System.out.println("Number Format Exception : " + e.toString());
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Excen]ption : " + e.toString());
        }

    }
}
