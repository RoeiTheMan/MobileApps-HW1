public class StandardAccount implements IAccount {
    private int accountNumber;
    private double balance;
    private double creditLimit;

    public StandardAccount(int accountNumber, double creditLimit) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        // If creditLimit is positive, force it to 0 per instructions
        if (creditLimit > 0) {
            this.creditLimit = 0;
        } else {
            this.creditLimit = creditLimit;
        }
    }

    @Override
    public void Deposit(double amount) {
        balance += amount;
    }

    @Override
    public double Withdraw(double amount) {
        // Calculate the maximum we can actually take [cite: 2222]
        // Max allowed = current balance - credit limit
        double maxAvailable = balance - creditLimit;

        double actualWithdrawn;
        if (amount > maxAvailable) {
            actualWithdrawn = maxAvailable; // Provide only what is allowed
        } else {
            actualWithdrawn = amount;
        }

        balance -= actualWithdrawn;
        return actualWithdrawn;
    }

    @Override
    public double GetCurrentBalance() {
        return balance;
    }

    @Override
    public int GetAccountNumber() {
        return accountNumber;
    }
}
