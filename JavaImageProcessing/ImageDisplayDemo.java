import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.List;
import javax.swing.*;

public class ImageDisplayDemo {
    public static void run(
            List<BufferedImage> originalImages,
            List<BufferedImage> noisyImages) {

        System.out.println("\n===== SIDE BY SIDE DISPLAY =====");

        int count = Math.min(originalImages.size(), noisyImages.size());
        if (count == 0) {
            System.out.println("No images available to display.");
            return;
        }

        // JFrame-এ Original এবং Noisy image পাশাপাশি দেখানো হবে
        JFrame frame = new JFrame("Original vs Noisy Images");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new GridLayout(count + 1, 2, 10, 10));

        frame.add(new JLabel("Original Image", SwingConstants.CENTER));
        frame.add(new JLabel("Noisy Image", SwingConstants.CENTER));

        for (int i = 0; i < count; i++) {
            BufferedImage original = originalImages.get(i);
            BufferedImage noisy = noisyImages.get(i);

            // Display-এর জন্য image resize করা হচ্ছে
            Image originalScaled = original.getScaledInstance(
                    300, 200, Image.SCALE_SMOOTH);
            Image noisyScaled = noisy.getScaledInstance(
                    300, 200, Image.SCALE_SMOOTH);

            JLabel originalLabel = new JLabel(new ImageIcon(originalScaled));
            JLabel noisyLabel = new JLabel(new ImageIcon(noisyScaled));

            originalLabel.setHorizontalAlignment(SwingConstants.CENTER);
            noisyLabel.setHorizontalAlignment(SwingConstants.CENTER);

            frame.add(originalLabel);
            frame.add(noisyLabel);
        }

        frame.setSize(700, 250 * (count + 1));
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
