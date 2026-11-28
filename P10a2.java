class InSufficientFundException extends Exception {
    public InSufficientFundException(String message) {
        super(message);
    }
}

class Account {
    private double balance;
    private static final double MIN_BALANCE = 1000.0;

    public Account(double initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " | New Balance: " + balance);
    }

    public void withdraw(double amount) throws InSufficientFundException {
        if (balance - amount < MIN_BALANCE) {
            throw new InSufficientFundException("Withdrawal denied! Minimum balance of " + MIN_BALANCE + " must be maintained.");
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount + " | Remaining Balance: " + balance);
    }
}

public class P10a2 {
    public static void main(String[] args) {
        Account acc = new Account(5000);
        acc.deposit(1500);
        try {
            acc.withdraw(2000);
            acc.withdraw(4000);
        } catch (InSufficientFundException e) {
            System.out.println("Custom Exception Caught: " + e.getMessage());
        }
    }
}
