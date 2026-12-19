
import java.util.*;

public class CSVCollectionDemo {

    // শিক্ষার্থীদের তথ্য ArrayList, HashSet ও HashMap-এ দেখায়।
    public static void run() {

        // CSV ফাইল থেকে শিক্ষার্থীদের তালিকা পড়ে।
        ArrayList<Student> students = CSVSortDemo.loadStudents();

        // HashSet-এ Student ID রাখা হচ্ছে
        // HashSet-এ শিক্ষার্থীদের আইডি রাখা হয়; একই আইডি একবারই থাকে।
        HashSet<Integer> studentIds = new HashSet<>();

        // HashMap-এ ID এবং Name রাখা হচ্ছে
        // HashMap-এ আইডির সঙ্গে শিক্ষার্থীর নাম রাখা হয়।
        HashMap<Integer, String> studentMap = new HashMap<>();

        for (Student s : students) {

            studentIds.add(s.id);

            studentMap.put(s.id, s.name);
        }

        System.out.println("\n===== ARRAYLIST =====");

        for (Student s : students) {
            s.display();
        }

        System.out.println("\n===== HASHSET =====");

        System.out.println(studentIds);

        System.out.println("\n===== HASHMAP =====");

        for (Map.Entry<Integer, String> entry :
                studentMap.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }
    }
}
