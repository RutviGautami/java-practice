import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class P12a1 {
    public static void main(String[] args) {
        String filename = args.length > 0 ? args[0] : "sample.txt";
        File file = new File(filename);
        int chars = 0, words = 0, lines = 0;

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                lines++;
                chars += line.length();
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    words += trimmed.split("\\s+").length;
                }
            }
            System.out.println("File: " + filename);
            System.out.println("Lines: " + lines + ", Words: " + words + ", Characters: " + chars);
        } catch (FileNotFoundException e) {
            System.out.println("Error: File '" + filename + "' does not exist.");
        }
    }
}
