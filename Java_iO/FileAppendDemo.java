package Java_iO;
import java.io.*;

public class FileAppendDemo {

    public static void run() {

        System.out.println("\n--- File Append ---");

        try {

            // true দিলে পুরোনো content-এর শেষে নতুন data যোগ হবে
            FileWriter writer = new FileWriter("data.txt", true);

            // নতুন text যোগ করা
            writer.write("This is appended text.\n");

            writer.write("Java File Handling is Easy.\n");

            // Writer বন্ধ করা
            writer.close();

            System.out.println("Data Appended Successfully!");

        } catch (IOException e) {

            System.out.println("Append Error!");

            e.printStackTrace();
        }
    }
}
