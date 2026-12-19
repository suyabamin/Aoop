import java.io.File;

// ছবির ইনপুট ও আউটপুট ফোল্ডারের সঠিক অবস্থান নির্ধারণ করে।
public final class ImagePaths {
    private ImagePaths() {}

    // বর্তমান ফোল্ডার অথবা JavaImageProcessing/images থেকে ছবি খোঁজে।
    public static File getImageFolder() {
        File localFolder = new File("images");
        if (localFolder.isDirectory()) {
            return localFolder;
        }

        File projectFolder = new File("JavaImageProcessing", "images");
        if (projectFolder.isDirectory()) {
            return projectFolder;
        }

        return localFolder;
    }

    // ইনপুট ছবির ফোল্ডারের পাশেই output ফোল্ডার নির্ধারণ করে।
    public static File getOutputFolder() {
        File imageFolder = getImageFolder();
        return new File(imageFolder.getParentFile(), "output");
    }
}
