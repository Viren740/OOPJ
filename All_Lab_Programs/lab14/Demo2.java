import java.io.FileOutputStream;
import java.io.IOException;

public class Demo2 {
    public static void main(String[] args) throws IOException {
        FileOutputStream fout = new FileOutputStream("d.txt");

        String s = "Hello World\nSu chale maja ma\nSui jav badha";

        fout.write(s.getBytes());

        fout.close();
    }
}
