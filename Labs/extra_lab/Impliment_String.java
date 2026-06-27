
public class Impliment_String {

    public static void main(String[] args) {
        String s1 = new String();
        s1 = "Viren";
        String s2 = "Chauhan";
        System.out.println("************* String Mathod **************");
        System.out.println("String length : " + s1.length());
        System.out.println("String to lowercase:" + s1.toLowerCase());
        System.out.println("String to upper case :" + s1.toUpperCase());
        System.out.println("String Concatination:" + s1.concat(s2));
        System.out.println("Index of String(1):" + s1.indexOf('r'));
        System.out.println("Index of String(2):" + s2.indexOf('n'));
        System.out.println("Substring:" + s1.substring(2) + " " + s2.substring(4));
        System.out.println("replace Char of String:" + s1.replace('V', 'C'));
        System.out.println("String compare :" + s1.compareTo(s2));
        System.out.println("************* Buffer Method ***************");
        StringBuffer s3 = new StringBuffer("Darshan");
        StringBuffer s4 = new StringBuffer("University");
        System.out.println("ori buffer: " + s4);
        System.out.println("append():" + s4.append("hello"));
        System.out.println("insert :" + s4.insert(3, 17));
        System.out.println("replace :" + s4.replace(2, 5, "$"));
        System.out.println("capacity :" + s4.capacity());
        System.out.println("delete :" + s4.delete(2, 7));
        System.out.println("************** Builder Method ***********");
        StringBuilder ibuild=new StringBuilder("builder");
        System.out.println(ibuild);
        System.out.println(ibuild.append("world"));
        
    }
}




