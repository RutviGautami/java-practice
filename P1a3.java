import java.util.Scanner;

public class P1a3 {
    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println("Command Line Input: " + String.join(" ", args));
        } else {
            System.out.println("No command line arguments provided.");
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text via Scanner: ");
        String input = sc.nextLine();
        System.out.println("Scanner Input: " + input);
        sc.close();
    }
}
