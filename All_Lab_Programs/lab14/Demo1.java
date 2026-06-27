import java.io.FileInputStream;
import java.io.IOException;

public class Demo1 {
    public static void main(String[] args) throws IOException {
        FileInputStream fin = new FileInputStream("a.txt");
        int i = fin.read();
        while (i != -1) {
            System.out.print((char) i);
            i = fin.read();
        }
        fin.close();
    }
}