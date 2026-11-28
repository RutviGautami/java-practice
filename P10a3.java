class DarshanUniException extends Exception {
    public DarshanUniException(String message) {
        super(message);
    }
}

public class P10a3 {
    static void verifyEnrollment(String code) throws DarshanUniException {
        if (code == null || !code.startsWith("2401")) {
            throw new DarshanUniException("Invalid Darshan University enrollment prefix: " + code);
        }
        System.out.println("Valid enrollment code: " + code);
    }

    public static void main(String[] args) {
        try {
            verifyEnrollment("24010101077");
            verifyEnrollment("19000000001");
        } catch (DarshanUniException e) {
            System.out.println("Caught DarshanUniException: " + e.getMessage());
        }
    }
}
