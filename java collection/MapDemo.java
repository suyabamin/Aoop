
import java.util.*;

public class MapDemo {

    // Main method থেকে call করার জন্য run method
    public static void run() {

        System.out.println("\n--- Map ---");

        // String হবে Key এবং Integer হবে Value
        Map<String, Integer> students = new HashMap<>();

        // Student-এর নাম এবং marks যোগ করা
        students.put("Rahim", 85);
        students.put("Karim", 75);
        students.put("Hasan", 95);
        students.put("Sunny", 90);

        // সম্পূর্ণ Map দেখানো
        System.out.println("Student Records: " + students);

        // Rahim-এর marks বের করা
        System.out.println("Rahim Marks: " + students.get("Rahim"));

        // Hasan নামের Key আছে কিনা পরীক্ষা করা
        if (students.containsKey("Hasan")) {

            System.out.println("Hasan Found!");

        } else {

            System.out.println("Hasan Not Found!");
        }

        // Rahim-এর marks পরিবর্তন করা
        students.put("Rahim", 90);

        // Karim-এর record remove করা
        students.remove("Karim");

        // Updated Map দেখানো
        System.out.println("Updated Records: " + students);

        // Map-এর প্রতিটি Key এবং Value দেখানো
        System.out.println("All Student Records:");

        for (String name : students.keySet()) {

            // Key ব্যবহার করে সংশ্লিষ্ট Value বের করা
            System.out.println(name + " = " + students.get(name));
        }
    }
}
