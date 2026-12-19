
import java.io.*;

public class CSVReadDemo {

    // CSV ফাইল পড়ে প্রতিটি ঘরের মান দেখায়।
    public static void run() {

        System.out.println("\n===== CSV FILE READING =====");

        // CSV file পড়ার জন্য BufferedReader
        // BufferedReader দিয়ে ফাইলটি খোলে এবং কাজ শেষে স্বয়ংক্রিয়ভাবে বন্ধ করে।
        try (BufferedReader br = new BufferedReader(
                new FileReader(CSVFiles.find("students.csv").toFile()))) {

            // ফাইল থেকে পড়া বর্তমান লাইনটি রাখে।
            String line;

            // প্রতিটি line একে একে পড়া হচ্ছে
            // ফাইলের শেষ পর্যন্ত এক লাইন করে পড়ে।
            while ((line = br.readLine()) != null) {

                // Comma দিয়ে data আলাদা করা হচ্ছে
                // কমা দিয়ে লাইনটিকে আলাদা আলাদা ঘরে ভাগ করে।
                String[] data = line.split(",");

                // প্রতিটি ঘরের মান ট্যাব দিয়ে আলাদা করে দেখায়।
                for (String value : data) {
                    System.out.print(value + "\t");
                }

                System.out.println();
            }

        } catch (IOException e) {
            System.out.println("File reading error: " + e.getMessage());
        }
    }
}
