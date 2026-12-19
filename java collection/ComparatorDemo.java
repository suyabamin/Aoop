import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ComparatorDemo {

    private static class Student {
        private final String name;
        private final int marks;

        private Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return name + " (" + marks + ")";
        }
    }

    private static List<Student> students() {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Rahim", 85));
        students.add(new Student("Karim", 70));
        students.add(new Student("Ayesha", 95));
        students.add(new Student("Nila", 60));
        return students;
    }

    public static void ascendingSort() {
        List<Student> students = students();
        students.sort(Comparator.comparingInt(student -> student.marks));
        System.out.println("Marks (ascending): " + students);
    }

    public static void descendingSort() {
        List<Student> students = students();
        students.sort(Comparator.comparingInt((Student student) -> student.marks).reversed());
        System.out.println("Marks (descending): " + students);
    }

    public static void nameSort() {
        List<Student> students = students();
        students.sort(Comparator.comparing(student -> student.name));
        System.out.println("Names (alphabetical): " + students);
    }
}
