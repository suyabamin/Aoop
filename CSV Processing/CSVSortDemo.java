
import java.io.*;
import java.util.*;

public class CSVSortDemo {

    // CSV file থেকে Student list তৈরি করা
    // CSV ফাইল থেকে শিক্ষার্থীদের তালিকা তৈরি করে।
    public static ArrayList<Student> loadStudents() {

        // পড়া শিক্ষার্থীদের তথ্য এই তালিকায় জমা হয়।
        ArrayList<Student> students = new ArrayList<>();

        // CSV ফাইলটি পড়ার জন্য খোলে।
        try (BufferedReader br = new BufferedReader(
                new FileReader(CSVFiles.find("students.csv").toFile()))) {

            String line;

            // প্রথম line হলো header, তাই skip করা হচ্ছে
            // প্রথম লাইনটি শিরোনাম, তাই সেটি বাদ দেওয়া হয়।
            br.readLine();

            // বাকি প্রতিটি লাইন থেকে শিক্ষার্থীর তথ্য পড়ে।
            while ((line = br.readLine()) != null) {

                // কমা অনুযায়ী ঘরগুলো ভাগ করে; শেষের খালি ঘরও সংরক্ষণ করে।
                String[] data = line.split(",", -1);
                // প্রয়োজনীয় তিনটি ঘর না থাকলে লাইনটি বাদ দেয়।
                if (data.length < 3) {
                    System.out.println("Skipping invalid CSV row: " + line);
                    continue;
                }

                // ঘরগুলোর মান থেকে শিক্ষার্থীর অবজেক্ট তৈরি করে।
                try {
                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    double marks = Double.parseDouble(data[2].trim());
                    students.add(new Student(id, name, marks));
                // আইডি বা নম্বর সংখ্যায় রূপান্তর করা না গেলে লাইনটি বাদ দেয়।
                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid CSV row: " + line);
                }
            }

        // ফাইল খোলা বা পড়ায় সমস্যা হলে কারণটি দেখায়।
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return students;
    }

    // Marks অনুযায়ী ascending sorting
    // প্রাপ্ত নম্বর কম থেকে বেশি ক্রমে সাজিয়ে দেখায়।
    public static void ascendingSort() {

        // সাজানোর জন্য CSV থেকে তালিকা পড়ে।
        ArrayList<Student> students = loadStudents();

        // নম্বরের ভিত্তিতে তালিকাটি ঊর্ধ্বক্রমে সাজায়।
        students.sort(Comparator.comparingDouble(s -> s.marks));

        System.out.println("\n===== ASCENDING SORT =====");

        for (Student s : students) {
            s.display();
        }
    }

    // Marks অনুযায়ী descending sorting
    // প্রাপ্ত নম্বর বেশি থেকে কম ক্রমে সাজিয়ে দেখায়।
    public static void descendingSort() {

        ArrayList<Student> students = loadStudents();

        // নম্বরের ভিত্তিতে তালিকাটি অবরোহী ক্রমে সাজায়।
        students.sort(Comparator.comparingDouble(
                (Student s) -> s.marks).reversed());

        System.out.println("\n===== DESCENDING SORT =====");

        for (Student s : students) {
            s.display();
        }
    }
}
