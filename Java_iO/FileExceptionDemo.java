package Java_iO;

import java.io.*;

public class FileExceptionDemo {

    public static void run() {

        System.out.println("\n--- Exception Handling ---");

        try {

            // এমন একটি File পড়ার চেষ্টা করা
            FileReader reader = new FileReader("unknown.txt");

            BufferedReader br = new BufferedReader(reader);

            // File-এর প্রথম line পড়া
            String line = br.readLine();

            System.out.println(line);

            br.close();

        } catch (FileNotFoundException e) {

            // File খুঁজে না পাওয়া গেলে এই অংশ চলবে
            System.out.println("File Not Found!");

        } catch (IOException e) {

            // অন্য কোনো reading error হলে এই অংশ চলবে
            System.out.println("File Reading Error!");
        }
    }
}
