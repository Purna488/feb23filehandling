import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CopyFileExample {

    public static void main(String[] args) {

        try {
            // Open source file for reading
            BufferedReader br = new BufferedReader(new FileReader("source.txt"));

            // Open destination file for writing (overwrite mode)
            BufferedWriter bw = new BufferedWriter(new FileWriter("destination.txt"));

            String line;

            // Read and write line by line
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();   // Preserve line structure
            }

            // Close resources
            br.close();
            bw.close();

            System.out.println("File copied successfully.");

        } catch (IOException e) {
            System.out.println("Error while copying file.");
            e.printStackTrace();
        }
    }
}