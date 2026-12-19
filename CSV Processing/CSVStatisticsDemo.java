
import java.util.*;

public class CSVStatisticsDemo {

    // CSV-তে থাকা নম্বরের সর্বোচ্চ, সর্বনিম্ন ও গড় বের করে।
    public static void run() {

        // CSV থেকে শিক্ষার্থীদের তালিকা পড়ে।
        ArrayList<Student> students = CSVSortDemo.loadStudents();

        // কোনো তথ্য না থাকলে হিসাব না করে ফিরে যায়।
        if (students.isEmpty()) {
            System.out.println("No student data found.");
            return;
        }

        // প্রথম শিক্ষার্থীর নম্বর দিয়ে প্রাথমিক মানগুলো নির্ধারণ করে।
        double max = students.get(0).marks;
        double min = students.get(0).marks;
        double sum = 0;

        // প্রতিটি student-এর marks পরীক্ষা করা হচ্ছে
        // প্রতিটি নম্বর পরীক্ষা করে সর্বোচ্চ, সর্বনিম্ন ও যোগফল বের করে।
        for (Student s : students) {

            if (s.marks > max) {
                max = s.marks;
            }

            if (s.marks < min) {
                min = s.marks;
            }

            sum += s.marks;
        }

        // Average বের করা
        // মোট নম্বরকে শিক্ষার্থীর সংখ্যা দিয়ে ভাগ করে গড় বের করে।
        double average = sum / students.size();

        System.out.println("\n===== CSV STATISTICS =====");

        System.out.println("Maximum Marks: " + max);
        System.out.println("Minimum Marks: " + min);
        System.out.println("Average Marks: " + average);
    }
}
