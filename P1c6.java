import java.util.Scanner;

public class P1c6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a single letter: ");
        char ch = Character.toLowerCase(sc.next().charAt(0));

        if (!Character.isLetter(ch)) {
            System.out.println(ch + " is not an alphabet letter.");
        } else if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println(ch + " is a Vowel.");
        } else {
            System.out.println(ch + " is a Consonant.");
        }
        sc.close();
    }
}
