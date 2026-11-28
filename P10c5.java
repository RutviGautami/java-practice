import java.util.Scanner;

class OutOfRangeException extends Exception {
    public OutOfRangeException(String message) {
        super(message);
    }
}

public class P10c5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number between 10 and 50: ");
        int n = sc.nextInt();
        try {
            if (n < 10 || n > 50) {
                throw new OutOfRangeException("Number " + n + " is out of range [10, 50].");
            }
            System.out.println("Square of " + n + " = " + (n * n));
        } catch (OutOfRangeException e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
