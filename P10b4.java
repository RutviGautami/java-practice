import java.util.Scanner;

public class P10b4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Num1: ");
            int num1 = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Enter Num2: ");
            int num2 = Integer.parseInt(sc.nextLine().trim());
            int result = num1 / num2;
            System.out.println("Result: " + result);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: Both Num1 and Num2 must be valid integers.");
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: Cannot divide by zero.");
        } finally {
            sc.close();
        }
    }
}
