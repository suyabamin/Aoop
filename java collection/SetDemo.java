
import java.util.*;

public class SetDemo {

    // Main method থেকে call করার জন্য run method
    public static void run() {

        System.out.println("\n--- Set ---");

        // Integer type-এর একটি HashSet তৈরি করা
        Set<Integer> numbers = new HashSet<>();

        // Set-এ number যোগ করা
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        // Duplicate number যোগ করার চেষ্টা
        // কিন্তু Set duplicate value রাখে না
        numbers.add(10);

        // Set-এর সব element দেখানো
        System.out.println("Set Elements: " + numbers);

        // 20 Set-এর মধ্যে আছে কিনা পরীক্ষা করা
        if (numbers.contains(20)) {

            System.out.println("20 Found!");

        } else {

            System.out.println("20 Not Found!");
        }

        // Set থেকে 30 remove করা
        numbers.remove(30);

        // Updated Set দেখানো
        System.out.println("Updated Set: " + numbers);

        // Set-এর মোট element সংখ্যা
        System.out.println("Total Elements: " + numbers.size());

    }
}
