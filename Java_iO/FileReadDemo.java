package Java_iO;
import java.io.*;

public class FileReadDemo {

    public static void run() {

        System.out.println("\n--- File Reading ---");

        try {

            // FileReader দিয়ে File open করা
            FileReader reader = new FileReader("data.txt");

            // BufferedReader দিয়ে সহজে line-by-line পড়া
            BufferedReader br = new BufferedReader(reader);

            String line;

            // যতক্ষণ File-এ line থাকবে ততক্ষণ পড়বে
            while ((line = br.readLine()) != null) {

                System.out.println(line);
            }

            // Reader বন্ধ করা
            br.close();

            System.out.println("Reading Completed!");

        } catch (IOException e) {

            System.out.println("Reading Error!");

            e.printStackTrace();
        }
    }
}
