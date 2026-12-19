import java.io.*;

public class CSVSearchDemo {

    // CSV ফাইলের লাইনগুলোর মধ্যে নির্দিষ্ট শব্দ খোঁজে।
    public static void run() {

        // যে শব্দটি খুঁজতে হবে।
        String searchWord = "Sunny";

        System.out.println("\n===== CSV WORD SEARCH =====");

        // শব্দটি পাওয়া গেছে কি না তা মনে রাখে।
        boolean found = false;

        // CSV ফাইলটি পড়ার জন্য খোলে।
        try (BufferedReader br = new BufferedReader(
                new FileReader(CSVFiles.find("students.csv").toFile()))) {

            // বর্তমান লাইন এবং লাইনের নম্বর রাখে।
            String line;
            int lineNumber = 0;

            // প্রতিটি লাইন পড়ে খোঁজার শব্দটির সঙ্গে মিলিয়ে দেখে।
            while ((line = br.readLine()) != null) {

                lineNumber++;

                // Case-insensitive search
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
