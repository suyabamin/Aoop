
import java.io.*;

public class TXTSearchDemo {

    // TXT ফাইলের প্রতিটি লাইনে নির্দিষ্ট শব্দ খোঁজে।
    public static void run() {

        // যে শব্দটি খুঁজতে হবে।
        String searchWord = "Java";

        System.out.println("\n===== TXT WORD SEARCH =====");

        // শব্দটি পাওয়া গেছে কি না তা মনে রাখে।
        boolean found = false;

        // notes.txt ফাইলটি পড়ার জন্য খোলে।
        try (BufferedReader br = new BufferedReader(
                new FileReader(CSVFiles.find("notes.txt").toFile()))) {

            // বর্তমান লাইন এবং লাইনের নম্বর রাখে।
            String line;
            int lineNumber = 0;

            // ফাইলের প্রতিটি লাইন পড়ে।
            while ((line = br.readLine()) != null) {

                lineNumber++;

                // প্রতিটি line-এ search word খোঁজা হচ্ছে
                // বড় ও ছোট হাতের অক্ষর উপেক্ষা করে শব্দটি খোঁজে।
                if (line.toLowerCase().contains(
                        searchWord.toLowerCase())) {

                    System.out.println("Found: " + line);
                    System.out.println("Line: " + lineNumber);

                    found = true;
                }
            }

            if (!found) {
                System.out.println("Word not found.");
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
