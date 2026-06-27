public class Dancing_String {
    public static void main(String[] args) {
     String s1 = "Chauhan Viren";
     for (int i = 0; i < s1.length(); i++) {
        char ch= s1.charAt(i);
        if(i%2==0)
        {
            System.out.print(Character.toLowerCase(ch));
        }
        else{
             System.out.print(Character.toUpperCase(ch));
        }         
     }

    }
}
