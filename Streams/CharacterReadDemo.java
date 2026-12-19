package Streams;

import java.io.FileReader;
import java.io.Reader;
import java.io.IOException;

public class CharacterReadDemo {

    public static void run() {

        String fileName = "character.txt";

        // Reader দিয়ে text ফাইল থেকে character পড়া হচ্ছে
        try (Reader reader = new FileReader(fileName)) {

            int data;

            // read() একবারে একটি character পড়ে
            // ফাইলের শেষ হলে -1 return করে
            while ((data = reader.read()) != -1) {

                System.out.print((char) data);
            }

            System.out.println();

        } catch (IOException e) {

            System.out.println("Read Error: " + e.getMessage());
        }
    }
}
