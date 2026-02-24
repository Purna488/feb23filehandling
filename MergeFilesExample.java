import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class MergeFilesExample {

    public static void main(String[] args) {

        try {
            // Reader for file1
            BufferedReader br1 = new BufferedReader(new FileReader("file1.txt"));

            // Reader for file2
            BufferedReader br2 = new BufferedReader(new FileReader("file2.txt"));

            // Writer for merged file (overwrite mode)
            BufferedWriter bw = new BufferedWriter(new FileWriter("merged.txt"));

            String line;

            // Read file1 and write to merged.txt
            while ((line = br1.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }

            // Read file2 and write to merged.txt
            while ((line = br2.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }

            // Close all resources
            br1.close();
            br2.close();
            bw.close();

            System.out.println("Files merged successfully.");

        } catch (IOException e) {
            System.out.println("Error while merging files.");
            e.printStackTrace();
        }
    }
}