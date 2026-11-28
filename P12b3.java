import java.io.FileInputStream;
import java.io.IOException;

public class P12b3 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java P12b3 <filename>");
            return;
        }

        int count = 0;
        try (FileInputStream fis = new FileInputStream(args[0])) {
            int ch;
            while ((ch = fis.read()) != -1) {
                if (ch == '5') {
                    count++;
                }
            }
            System.out.println("Occurrences of digit '5': " + count);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
