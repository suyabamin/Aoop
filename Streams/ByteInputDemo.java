package Streams;

import java.io.FileInputStream;
import java.io.InputStream;
import java.io.IOException;

public class ByteInputDemo {

    public static void run() {

        // যে ফাইল থেকে byte পড়ব
        String fileName = "input.txt";

        // try-with-resources কাজ শেষে Stream নিজে থেকেই বন্ধ করে
        try (InputStream input = new FileInputStream(fileName)) {

            int data;

            // read() একবারে একটি byte পড়ে
            // ফাইলের শেষ হলে -1 return করে
            while ((data = input.read()) != -1) {

                // উদাহরণ হিসেবে byte-কে character হিসেবে দেখানো হচ্ছে
                System.out.print((char) data);
            }

            System.out.println();

        } catch (IOException e) {

            // ফাইল না পাওয়া গেলে বা অন্য সমস্যা হলে error দেখাবে
            System.out.println("Input Error: " + e.getMessage());
        }
    }
}
