import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class P13a1 {
    public static void main(String[] args) {
        String filename = "students_buffered.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("101,Rutvi Gautami,8.64");
            writer.newLine();
            writer.write("102,Neha Sharma,8.35");
            writer.newLine();
            System.out.println("Written student records via BufferedWriter.");
        } catch (IOException e) {
            System.out.println("Write Error: " + e.getMessage());
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            System.out.println("Reading student records via BufferedReader:");
            while ((line = reader.readLine()) != null) {
                System.out.println("  " + line);
            }
        } catch (IOException e) {
            System.out.println("Read Error: " + e.getMessage());
        }
    }
}
