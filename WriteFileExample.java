import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

public class WriteFileExample {

    public static void main(String[] args) {

        try {
            
            FileWriter fw = new FileWriter("sample.txt", false);

            
            BufferedWriter bw = new BufferedWriter(fw);

            
            bw.write("Line 1: Java is powerful.");
            bw.newLine();

            bw.write("Line 2: File handling is easy.");
            bw.newLine();

            bw.write("Line 3: BufferedWriter improves performance.");
            bw.newLine();

            bw.write("Line 4: Overwriting existing content.");
            bw.newLine();

            bw.write("Line 5: End of file.");
            bw.newLine();

            
            bw.close();
            fw.close();

            System.out.println("Data written successfully (Overwritten).");

        } catch (IOException e) {
            System.out.println("Error while writing to file.");
            e.printStackTrace();
        }
    }
}