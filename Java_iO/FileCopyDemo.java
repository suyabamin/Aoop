package Java_iO;

import java.io.*;

public class FileCopyDemo {

    public static void run() {

        System.out.println("\n--- File Copy ---");

        try {

            // Original File থেকে data পড়া
            FileReader reader = new FileReader("data.txt");

            BufferedReader br = new BufferedReader(reader);

            // Destination File-এ data লেখা
            FileWriter writer = new FileWriter("copy.txt");

            String line;

            // এক লাইন করে পড়া এবং copy করা
            while ((line = br.readLine()) != null) {

                writer.write(line);

                writer.write("\n");
            }

            // File বন্ধ করা
            br.close();

            writer.close();

            System.out.println("File Copied Successfully!");

        } catch (IOException e) {

            System.out.println("Copy Error!");

            e.printStackTrace();
        }
    }
}
