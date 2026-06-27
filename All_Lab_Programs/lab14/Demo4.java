import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Demo4 {
    public static void main(String[] args) throws IOException{
        BufferedWriter bw = new BufferedWriter(new FileWriter("d.txt",true));

        String s = "\nHello Harshil";

        bw.write(s);

        bw.close();
    }
}
