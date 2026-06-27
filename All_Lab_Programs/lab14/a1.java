import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class a1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("a.txt"));

        String str;
        int ch=0;
        int words=0;
        int line=0;
        while ((str = br.readLine()) != null) {
            ch = str.length();

           

            line++;
        }
    }
}
