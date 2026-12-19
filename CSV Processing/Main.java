
public class Main {

    // প্রোগ্রাম চালু হলে এই main পদ্ধতি থেকে কাজ শুরু হয়।
    public static void main(String[] args) {

        System.out.println("===== JAVA CSV PROCESSING =====");

        // CSV পড়া, সাজানো, পরিসংখ্যান ও collection-এর উদাহরণ চালায়।
        CSVReadDemo.run();

        CSVSortDemo.ascendingSort();

        CSVSortDemo.descendingSort();

        CSVStatisticsDemo.run();

        CSVCollectionDemo.run();

        // CSV ও TXT ফাইলে শব্দ খোঁজার উদাহরণ চালায়।
        CSVSearchDemo.run();

        TXTSearchDemo.run();

    }
}
