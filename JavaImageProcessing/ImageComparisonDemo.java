import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.*;

public class ImageComparisonDemo {
    // দুইটি image-এর pixel difference বের করা
    public static BufferedImage getDifference(
            BufferedImage original, BufferedImage noisy) {

        int width = Math.min(original.getWidth(), noisy.getWidth());
        int height = Math.min(original.getHeight(), noisy.getHeight());

        BufferedImage difference = new BufferedImage(
                width, height, BufferedImage.TYPE_INT_RGB);

        double totalDifference = 0;
        long totalChannels = (long) width * height * 3;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb1 = original.getRGB(x, y);
                int rgb2 = noisy.getRGB(x, y);

                int r1 = (rgb1 >> 16) & 0xff;
                int g1 = (rgb1 >> 8) & 0xff;
                int b1 = rgb1 & 0xff;

                int r2 = (rgb2 >> 16) & 0xff;
                int g2 = (rgb2 >> 8) & 0xff;
                int b2 = rgb2 & 0xff;

                int redDiff = Math.abs(r1 - r2);
                int greenDiff = Math.abs(g1 - g2);
                int blueDiff = Math.abs(b1 - b2);

                totalDifference += redDiff + greenDiff + blueDiff;

                int diffRGB = (redDiff << 16)
                        | (greenDiff << 8) | blueDiff;
                difference.setRGB(x, y, diffRGB);
            }
        }

        // Mean Absolute Error (MAE) হিসাব
        double mae = totalDifference / totalChannels;
        System.out.println("Image Width: " + width);
        System.out.println("Image Height: " + height);
        System.out.println("Mean Absolute Error: " + mae);

        return difference;
    }

    public static void run(
            List<BufferedImage> originalImages,
            List<BufferedImage> noisyImages) {

        System.out.println("\n===== IMAGE COMPARISON =====");

        // ছবির প্রজেক্ট ফোল্ডারের ভেতরে output ফোল্ডার তৈরি করে।
        File outputFolder = ImagePaths.getOutputFolder();
        outputFolder.mkdirs();

        int count = Math.min(originalImages.size(), noisyImages.size());

        for (int i = 0; i < count; i++) {
            BufferedImage original = originalImages.get(i);
            BufferedImage noisy = noisyImages.get(i);

            System.out.println("\nImage " + (i + 1));
            BufferedImage difference = getDifference(original, noisy);

            try {
                // Difference image PNG হিসেবে save করা হচ্ছে
                File outputFile = new File(
                        outputFolder, "image" + (i + 1) + "_difference.png");
                ImageIO.write(difference, "png", outputFile);
                System.out.println("Difference saved: " + outputFile.getPath());
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }

            // Original, Noisy এবং Difference image পাশাপাশি দেখানো
            showComparison(original, noisy, difference, i + 1);
        }
    }

    public static void showComparison(
            BufferedImage original, BufferedImage noisy,
            BufferedImage difference, int imageNumber) {

        JFrame frame = new JFrame("Image Comparison " + imageNumber);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new GridLayout(2, 3, 10, 10));

        frame.add(new JLabel("Original", SwingConstants.CENTER));
        frame.add(new JLabel("Noisy", SwingConstants.CENTER));
        frame.add(new JLabel("Difference", SwingConstants.CENTER));

        Image img1 = original.getScaledInstance(250, 200, Image.SCALE_SMOOTH);
        Image img2 = noisy.getScaledInstance(250, 200, Image.SCALE_SMOOTH);
        Image img3 = difference.getScaledInstance(250, 200, Image.SCALE_SMOOTH);

        frame.add(new JLabel(new ImageIcon(img1)));
        frame.add(new JLabel(new ImageIcon(img2)));
        frame.add(new JLabel(new ImageIcon(img3)));

        frame.setSize(800, 300);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
