package Streams;

import java.io.FileWriter;
import java.io.Writer;
import java.io.IOException;

public class CharacterWriteDemo {

    public static void run() {

        String fileName = "character.txt";

        // Writer দিয়ে text বা character লেখা হচ্ছে
        // FileWriter-এর default constructor আগের content overwrite করে
        try (Writer writer = new FileWriter(fileName)) {

            String message = "Hello Java Character Stream!";

            // সম্পূর্ণ text ফাইলে লেখা হচ্ছে
            writer.write(message);

            System.out.println("Character data written successfully!");

        } catch (IOException e) {

            System.out.println("Write Error: " + e.getMessage());
        }
    }
}
