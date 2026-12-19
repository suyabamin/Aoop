package Streams;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== INPUT STREAM =====");
        // InputStream দিয়ে input.txt ফাইল থেকে byte পড়া
        ByteInputDemo.run();

        System.out.println("\n===== OUTPUT STREAM =====");
        // OutputStream দিয়ে output.txt ফাইলে byte লেখা
        ByteOutputDemo.run();

        System.out.println("\n===== BINARY STREAM =====");
        // Binary Stream দিয়ে photo.jpg কপি করা
        BinaryFileCopyDemo.run();

        System.out.println("\n===== CHARACTER STREAM =====");
        // Character Stream দিয়ে text ফাইলে লেখা
        CharacterWriteDemo.run();

        // Character Stream দিয়ে text ফাইল থেকে পড়া
        CharacterReadDemo.run();
    }
}
