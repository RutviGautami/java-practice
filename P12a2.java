import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class P12a2 {
    public static void main(String[] args) {
        Path file1 = Path.of(args.length > 0 ? args[0] : "file1.txt");
        Path file2 = Path.of(args.length > 1 ? args[1] : "file2.txt");

        try {
            if (!Files.exists(file1)) {
                Files.writeString(file1, "word1 is used here. Replace word1 with word2 in this file.");
            }
            String content = Files.readString(file1);
            int count = 0;
            int idx = 0;
            while ((idx = content.indexOf("word1", idx)) != -1) {
                count++;
                idx += "word1".length();
            }
            String updated = content.replace("word1", "word2");
            Files.writeString(file2, updated);
            System.out.println("Replacements made: " + count);
            System.out.println("Output written to: " + file2);
        } catch (IOException e) {
            System.out.println("I/O Error: " + e.getMessage());
        }
    }
}
