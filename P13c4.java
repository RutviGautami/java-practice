import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class P13c4 {
    public static void main(String[] args) {
        String file = "students_data.dat";

        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(file))) {
            dos.writeInt(2);
            dos.writeInt(1);
            dos.writeUTF("Rutvi Gautami");
            dos.writeDouble(8.64);
            dos.writeInt(2);
            dos.writeUTF("Aarav Patel");
            dos.writeDouble(8.42);
            System.out.println("Student records saved via DataOutputStream.");
        } catch (IOException e) {
            System.out.println("Write Error: " + e.getMessage());
        }

        try (DataInputStream dis = new DataInputStream(new FileInputStream(file))) {
            int count = dis.readInt();
            System.out.println("Reading " + count + " records via DataInputStream:");
            for (int i = 0; i < count; i++) {
                int id = dis.readInt();
                String name = dis.readUTF();
                double spi = dis.readDouble();
                System.out.println("  ID: " + id + ", Name: " + name + ", SPI: " + spi);
            }
        } catch (IOException e) {
            System.out.println("Read Error: " + e.getMessage());
        }
    }
}
