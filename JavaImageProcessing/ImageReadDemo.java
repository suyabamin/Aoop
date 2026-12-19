import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;

public class ImageReadDemo {
    public static List<BufferedImage> run() {
        System.out.println("\n===== IMAGE READING =====");
        List<BufferedImage> images = new ArrayList<>();

        // images folder-এর সব file নেওয়া হচ্ছে
        // উভয় সম্ভাব্য কাজের ফোল্ডার থেকে ছবির ফোল্ডার খুঁজে নেয়।
        File folder = ImagePaths.getImageFolder();
        File[] files = folder.listFiles();

        if (files == null) {
            System.out.println("Images folder not found!");
            return images;
        }

        // প্রতিটি JPG/JPEG file পরীক্ষা করা হচ্ছে
        for (File file : files) {
            String name = file.getName().toLowerCase();

            if (name.endsWith(".jpg") || name.endsWith(".jpeg")) {
                try {
                    BufferedImage image = ImageIO.read(file);

                    if (image != null) {
                        images.add(image);
                        System.out.println("Image: " + file.getName());
                        System.out.println("Width: " + image.getWidth());
                        System.out.println("Height: " + image.getHeight());
                    } else {
                        System.out.println("Invalid image: " + file.getName());
                    }
                } catch (IOException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }

        System.out.println("Total Images: " + images.size());
        return images;
    }
}
