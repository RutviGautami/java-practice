final class ImmutableConstants {
    final double PI = 3.14159;

    final void displayConstant() {
        System.out.println("Final constant PI = " + PI);
    }
}

public class P7a5 {
    public static void main(String[] args) {
        final int MAX_USERS = 100;
        System.out.println("Final variable MAX_USERS = " + MAX_USERS);

        ImmutableConstants obj = new ImmutableConstants();
        obj.displayConstant();
    }
}
