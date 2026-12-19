package Java_iO;

import java.io.File;

public class FileInfoDemo {

    public static void run() {
        System.out.println("\n--- File Information ---");

        File file = new File("data.txt");

        if (!file.exists()) {
            System.out.println("File does not exist: " + file.getName());
            return;
        }

        System.out.println("Name: " + file.getName());
        System.out.println("Absolute path: " + file.getAbsolutePath());
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());
        System.out.println("Directory: " + file.isDirectory());
        System.out.println("Size: " + file.length() + " bytes");
    }
}
