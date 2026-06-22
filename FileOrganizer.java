import java.util.*;

public class FileOrganizer {
    public static String getExtension(String file) {
        int dot = file.lastIndexOf('.');
        if (dot == -1) return "";
        return file.substring(dot + 1).toLowerCase();
    }

    public static String categorize(String ext) {
        switch (ext) {
            case "txt": case "doc": return "Document";
            case "jpg": case "png": return "Image";
            case "mp3": case "wav": return "Audio";
            case "mp4": case "avi": return "Video";
            default: return "Unknown";
        }
    }

    public static String newName(String file, String category, int index) {
        return category + "_" + index + "." + getExtension(file);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter filenames (comma separated):");
        String[] files = sc.nextLine().split(",");

        int count = 1;
        System.out.printf("%-20s %-15s %-20s\n", "Original", "Category", "New Name");
        for (String f : files) {
            f = f.trim();
            String ext = getExtension(f);
            String cat = categorize(ext);
            String newName = newName(f, cat, count++);
            System.out.printf("%-20s %-15s %-20s\n", f, cat, newName);
        }
        sc.close();
    }
}
