import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Demo3 {
    public static void main(String[] args) throws IOException {
        FileReader fr = new FileReader("a.txt");
        BufferedReader br = new BufferedReader(fr);
        // BufferedReaderv br = new BufferedReader(new FileReader("a.txt"));
        String s;

        while ((s=br.readLine()) != null) {
            System.out.println(s);
        }
        br.close();
    }
}
