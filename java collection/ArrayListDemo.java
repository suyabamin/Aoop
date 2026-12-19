
import java.util.*;

public class ArrayListDemo {

    // Main method থেকে এই method call হবে
    public static void run() {

        System.out.println("\n--- ArrayList ---");

        // Integer type-এর একটি ArrayList তৈরি করা
        ArrayList<Integer> marks = new ArrayList<>();

        // ArrayList-এ marks যোগ করা
        marks.add(85);
        marks.add(70);
        marks.add(95);
        marks.add(60);

        // ArrayList-এর সব marks দেখানো
        System.out.println("Original Marks: " + marks);

        // Index 0-তে থাকা প্রথম element দেখানো
        System.out.println("First Element: " + marks.get(0));

        // Index 1-এর marks পরিবর্তন করে 90 করা
        marks.set(1, 90);

        // 60 value-টি ArrayList থেকে remove করা
        marks.remove(Integer.valueOf(60));

        // সব পরিবর্তনের পর updated ArrayList দেখানো
        System.out.println("Updated Marks: " + marks);

        // ArrayList-এ মোট কয়টি element আছে
        System.out.println("Total Elements: " + marks.size());
    }
}
