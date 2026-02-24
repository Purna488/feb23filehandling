import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CountWordsExample {

    public static void main(String[] args) {

        int wordCount = 0;

        try {
            FileReader fr = new FileReader("sample.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;

            
            while ((line = br.readLine()) != null) {

                
                String[] words = line.split(" ");

                
                wordCount += words.length;
            }

            br.close();
            fr.close();

            System.out.println("Total number of words: " + wordCount);

        } catch (IOException e) {
            System.out.println("Error while reading file.");
            e.printStackTrace();
        }
    }
}