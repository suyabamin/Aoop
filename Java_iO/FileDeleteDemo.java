package Java_iO;

import java.io.*;

public class FileDeleteDemo {

    public static void run() {

        System.out.println("\n--- File Delete ---");

        // যে File delete করতে চাই
        File file = new File("copy.txt");

        // File delete করা
        if (file.delete()) {

            System.out.println("File Deleted Successfully!");

        } else {

            System.out.println("File Could Not Be Deleted!");
        }
    }
}
