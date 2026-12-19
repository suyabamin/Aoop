
public class Main {

    public static void main(String[] args) {

        // ==================================
        // Java Collection Framework
        // ==================================

        System.out.println("===== JAVA COLLECTION =====");

        // ArrayList-এর method call
        ArrayListDemo.run();

        // List-এর method call
        ListDemo.run();

        // Set-এর method call
        SetDemo.run();

      // Map-এর method call
        MapDemo.run();
 

        // ==================================
        // Comparator and Sorting
        // ==================================

        System.out.println("\n===== COMPARATOR =====");

        // Marks ছোট থেকে বড় সাজানো
        ComparatorDemo.ascendingSort();

        // Marks বড় থেকে ছোট সাজানো
        ComparatorDemo.descendingSort();

        // Student-এর নাম অনুযায়ী সাজানো
        ComparatorDemo.nameSort();
        

    }
}
