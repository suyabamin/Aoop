package Streams;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;

public class BinaryFileCopyDemo {

    public static void run() {

        // Project folder-এ থাকা source image
        String sourceFile = "photo.jpg";

        // কপি করা image-এর নাম
        String destinationFile = "photo_copy.jpg";

        // একবারে 1024 byte পড়ার জন্য buffer
        byte[] buffer = new byte[1024];

        // Input ও Output Stream একসাথে খোলা হচ্ছে
        try (
            InputStream input = new FileInputStream(sourceFile);
            OutputStream output = new FileOutputStream(destinationFile)
        ) {

            int bytesRead;

            // ফাইলের সব byte পড়া শেষ না হওয়া পর্যন্ত loop চলবে
            while ((bytesRead = input.read(buffer)) != -1) {

                // যত byte পড়া হয়েছে, শুধু তত byte-ই destination-এ লেখা হবে
                output.write(buffer, 0, bytesRead);
            }

            System.out.println("Image copied successfully!");

        } catch (IOException e) {

            System.out.println("Copy Error: " + e.getMessage());
        }
    }
}
