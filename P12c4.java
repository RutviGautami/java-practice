import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

class StudentIO {
    int id;
    String name;
    double spi;

    StudentIO(int id, String name, double spi) {
        this.id = id;
        this.name = name;
        this.spi = spi;
    }

    String serialize() {
        return id + "," + name + "," + spi + "\n";
    }
}

public class P12c4 {
    public static void main(String[] args) {
        String path = "students_stream.txt";
        StudentIO[] list = {
            new StudentIO(1, "Rutvi Gautami", 8.64),
            new StudentIO(2, "Aarav Patel", 8.40)
        };

        try (FileOutputStream fos = new FileOutputStream(path)) {
            for (StudentIO s : list) {
                fos.write(s.serialize().getBytes(StandardCharsets.UTF_8));
            }
            System.out.println("Students written using FileOutputStream.");
        } catch (IOException e) {
            System.out.println("Write Error: " + e.getMessage());
        }

        try (FileInputStream fis = new FileInputStream(path)) {
            byte[] data = fis.readAllBytes();
            System.out.println("Students read via FileInputStream:\n" + new String(data, StandardCharsets.UTF_8));
        } catch (IOException e) {
            System.out.println("Read Error: " + e.getMessage());
        }
    }
}
