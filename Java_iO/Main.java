package Java_iO;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== JAVA FILE I/O =====");

        // File তৈরি করা
        FileCreateDemo.run();

        // File-এর তথ্য দেখা
        FileInfoDemo.run();

        // File-এ data লেখা
        FileWriteDemo.run();

        // File থেকে data পড়া
        FileReadDemo.run();

        // File-এর শেষে নতুন data যোগ করা
        FileAppendDemo.run();

        // File copy করা
        FileCopyDemo.run();

        // Exception handling পরীক্ষা করা
        FileExceptionDemo.run();

        // File delete করার method
        // এটি সব কাজ শেষে call করা উচিত
         FileDeleteDemo.run();

    }
}
