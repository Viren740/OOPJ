
public class Count_Obj {
    static int count = 0;
    Count_Obj() {
        count++;
    }
    public static void main(String[] args) {
        Count_Obj obj1 = new Count_Obj();
        Count_Obj obj2 = new Count_Obj();
        Count_Obj obj3 = new Count_Obj();
        System.out.println("Number of objects created: " + count);
    }
}
