package Streams;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.IOException;

public class ByteOutputDemo {

    public static void run() {

        String fileName = "output.txt";

        // OutputStream দিয়ে ফাইলে byte লেখা হচ্ছে
        // এই constructor আগের content overwrite করে
        try (OutputStream output = new FileOutputStream(fileName)) {

            String message = "Hello Java OutputStream!";

            // String-কে byte array-তে রূপান্তর করা হচ্ছে
            byte[] data = message.getBytes();

            // byte array ফাইলে লেখা হচ্ছে
            output.write(data);

            System.out.println("Data written successfully!");

        } catch (IOException e) {

            System.out.println("Output Error: " + e.getMessage());
        }
    }
}
