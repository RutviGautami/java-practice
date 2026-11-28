import java.io.FileOutputStream;
import java.io.IOException;

public class P13a2 {
    public static void main(String[] args) throws InterruptedException {
        Thread writerThread = new Thread(() -> {
            try (FileOutputStream fos = new FileOutputStream("binary_output.bin")) {
                for (int i = 1; i <= 5; i++) {
                    fos.write(i * 10);
                    System.out.println("Writer wrote byte: " + (i * 10));
                    Thread.yield();
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                System.out.println("Writer thread was interrupted safely.");
            } catch (IOException e) {
                System.out.println("I/O Error: " + e.getMessage());
            }
        });

        Thread monitorThread = new Thread(() -> {
            try {
                Thread.sleep(250);
                System.out.println("Monitor checking writerThread...");
                if (writerThread.isAlive()) {
                    writerThread.interrupt();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        writerThread.start();
        monitorThread.start();
        writerThread.join();
        monitorThread.join();
        System.out.println("Binary file multithreading lab completed.");
    }
}
