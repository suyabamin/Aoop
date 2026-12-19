
import java.util.*;

public class ListDemo {

    // Main method থেকে call করার জন্য run method
    public static void run() {

        System.out.println("\n--- List ---");

        // List interface ব্যবহার করে ArrayList তৈরি করা
        List<Integer> numbers = new ArrayList<>();

        // List-এ number যোগ করা
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(20);

        // List-এর সব number দেখানো
        System.out.println("Numbers: " + numbers);

        // Index 1-এর element দেখানো
        System.out.println("Index 1: " + numbers.get(1));

        // List-এর মধ্যে 20 আছে কিনা পরীক্ষা করা
        if (numbers.contains(20)) {

            System.out.println("20 Found!");

        } else {

            System.out.println("20 Not Found!");
        }

        // For-each loop দিয়ে সব number দেখানো
        System.out.println("All Elements:");

        for (int number : numbers) {

            System.out.println(number);
        }
    }
}
