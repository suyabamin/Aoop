package Java_iO;

import java.io.*;

public class FileWriteDemo {

    public static void run() {

        System.out.println("\n--- File Writing ---");

        try {

            // FileWriter তৈরি করা
            // false দিলে পুরোনো content overwrite হবে
            FileWriter writer = new FileWriter("data.txt", false);

            // File-এর মধ্যে text লেখা
            writer.write("Hello Java File I/O!\n");

            writer.write("My Name is Sunny.\n");

            writer.write("I am learning Java Programming.\n");

            // FileWriter বন্ধ করা
            writer.close();

            System.out.println("Data Written Successfully!");

        } catch (IOException e) {

            System.out.println("Writing Error!");

            e.printStackTrace();
        }
    }
}
