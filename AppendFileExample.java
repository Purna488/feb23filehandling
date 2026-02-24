import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

public class AppendFileExample {

    public static void main(String[] args) {

        try {
            
            FileWriter fw = new FileWriter("sample.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);

            
            bw.newLine();
            bw.write("Appended Line 1: This is additional content.");
            bw.newLine();
            bw.write("Appended Line 2: Old data is preserved.");

            
            bw.close();
            fw.close();

            System.out.println("Data appended successfully.");

        } catch (IOException e) {
            System.out.println("Error while appending to file.");
            e.printStackTrace();
        }
    }
}
