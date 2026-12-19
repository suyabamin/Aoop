import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.imageio.ImageIO;

public class ImageNoiseDemo {
    // Original image-এ random noise যোগ করার method
    public static BufferedImage addNoise(BufferedImage original) {
        int width = original.getWidth();
        int height = original.getHeight();

        BufferedImage noisyImage = new BufferedImage(
                width, height, BufferedImage.TYPE_INT_RGB);

        Random random = new Random();

        // প্রতিটি pixel-এর উপর কাজ করা হচ্ছে
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = original.getRGB(x, y);

                int red = (rgb >> 16) & 0xff;
                int green = (rgb >> 8) & 0xff;
                int blue = rgb & 0xff;

                // প্রতিটি color channel-এ -30 থেকে +30 noise
                red += random.nextInt(61) - 30;
                green += random.nextInt(61) - 30;
                blue += random.nextInt(61) - 30;

                // RGB value 0 থেকে 255-এর মধ্যে রাখা হচ্ছে
                red = Math.max(0, Math.min(255, red));
                green = Math.max(0, Math.min(255, green));
                blue = Math.max(0, Math.min(255, blue));

                int newRGB = (red << 16) | (green << 8) | blue;
                noisyImage.setRGB(x, y, newRGB);
            }
        }
        return noisyImage;
    }

    public static List<BufferedImage> run(List<BufferedImage> images) {
        System.out.println("\n===== ADDING IMAGE NOISE =====");
        List<BufferedImage> noisyImages = new ArrayList<>();

        // Output folder তৈরি করা হচ্ছে
        // ছবির প্রজেক্ট ফোল্ডারের ভেতরে output ফোল্ডার তৈরি করে।
        File outputFolder = ImagePaths.getOutputFolder();
        outputFolder.mkdirs();

        int count = 1;
        for (BufferedImage original : images) {
            BufferedImage noisy = addNoise(original);
            noisyImages.add(noisy);

            try {
                File outputFile = new File(
                        outputFolder, "image" + count + "_noisy.jpg");
                ImageIO.write(noisy, "jpg", outputFile);
                System.out.println("Saved: " + outputFile.getPath());
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
            count++;
        }
        return noisyImages;
    }
}
