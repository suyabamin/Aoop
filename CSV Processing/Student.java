
public class Student {

    // শিক্ষার্থীর আইডি, নাম এবং প্রাপ্ত নম্বর সংরক্ষণ করে।
    int id;
    String name;
    double marks;

    // Constructor দিয়ে Student object তৈরি করা হয়
    // দেওয়া তথ্য দিয়ে নতুন শিক্ষার্থীর অবজেক্ট তৈরি করে।
    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Student-এর তথ্য সুন্দরভাবে দেখানোর জন্য
    // শিক্ষার্থীর সব তথ্য এক লাইনে দেখায়।
    public void display() {
        System.out.println(id + " " + name + " " + marks);
    }
}
