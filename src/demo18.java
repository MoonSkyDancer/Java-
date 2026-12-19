import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class demo18 {
    public static void main(String[] args) {
        try(FileWriter fw = new FileWriter("hello.txt")){
            fw.write("hello world");
            fw.write("JAVA IO流");
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileReader fr =new FileReader("hello.txt")){
            int ch;
            while ((ch=fr.read())!=-1){
                System.out.print((char) ch);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
