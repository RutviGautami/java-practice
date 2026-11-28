import java.util.Scanner;

public class P1a4 {
    public static void main(String[] args) {
        if (args.length >= 2) {
            int a = Integer.parseInt(args[0]);
            int b = Integer.parseInt(args[1]);
            System.out.println("Sum (CLI): " + (a + b));
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println("Sum (Scanner): " + (x + y));
        sc.close();
    }
}
