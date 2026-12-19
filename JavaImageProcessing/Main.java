import java.awt.image.BufferedImage;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== JAVA IMAGE PROCESSING =====");

        // Topic 8: একাধিক JPG image read করা
        List<BufferedImage> originalImages = ImageReadDemo.run();

        if (originalImages.isEmpty()) {
            System.out.println("No JPG images found!");
            return;
        }

        // Topic 9: Original image-এ noise যোগ করা
        List<BufferedImage> noisyImages = ImageNoiseDemo.run(originalImages);

        // Topic 10: Original এবং noisy image পাশাপাশি দেখানো
        ImageDisplayDemo.run(originalImages, noisyImages);

        // Topic 10: Image difference এবং comparison
        ImageComparisonDemo.run(originalImages, noisyImages);

        System.out.println("\n===== PROCESSING COMPLETED =====");
    }
}
