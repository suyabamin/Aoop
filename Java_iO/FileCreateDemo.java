package Java_iO;

import java.io.*;

public class FileCreateDemo {

    public static void run() {

        System.out.println("\n--- File Creation ---");

        // data.txt নামে File object তৈরি করা
        File file = new File("data.txt");

        try {

            // নতুন File তৈরি করা
            if (file.createNewFile()) {

                System.out.println("File Created Successfully!");

            } else {

                System.out.println("File Already Exists!");
            }

        } catch (IOException e) {

            // File তৈরি করতে সমস্যা হলে error দেখাবে
            System.out.println("An Error Occurred!");

            e.printStackTrace();
        }
    }
}
