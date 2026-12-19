import java.nio.file.Files;
import java.nio.file.Path;

// প্রজেক্টের মূল ফোল্ডার অথবা CSV Processing ফোল্ডার থেকে ডেটা ফাইল খুঁজে বের করে।
public final class CSVFiles {
    // এই সহায়ক ক্লাসের অবজেক্ট তৈরি করা হবে না।
    private CSVFiles() {}

    // দেওয়া নামের ফাইলটি কোন পথে আছে তা খুঁজে ফেরত দেয়।
    public static Path find(String fileName) {
        // প্রথমে বর্তমান ফোল্ডারে ফাইলটি খোঁজা হয়।
        Path local = Path.of(fileName);
        if (Files.exists(local)) {
            return local;
        }

        // বর্তমান ফোল্ডারে না পেলে CSV Processing ফোল্ডারে খোঁজা হয়।
        Path inFolder = Path.of("CSV Processing", fileName);
        if (Files.exists(inFolder)) {
            return inFolder;
        }

        return local;
    }
}
