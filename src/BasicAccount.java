public class BasicAccount implements IAccount {
    private int accountNumber;
    private double balance;
    private double withdrawalLimit;

    public BasicAccount(int accountNumber, double withdrawalLimit) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        this.withdrawalLimit = withdrawalLimit;
    }

    @Override
    public void Deposit(double amount) {
        balance += amount;
    }

    @Override
    public double Withdraw(double amount) {
        // Basic accounts have a credit limit of zero [cite: 2231]
        // They also have a single withdrawal limit [cite: 2232]

        // We calculate the maximum possible withdrawal based on three things:
        // 1. The amount requested
        // 2. The single-transaction limit (withdrawalLimit)
        // 3. The current balance (since we can't go below zero)

        double amountToProcess = amount;

        // Rule 1: Limit by the withdrawalLimit
        if (amountToProcess > withdrawalLimit) {
            amountToProcess = withdrawalLimit;
        }

        // Rule 2: Limit by current balance (can't go below zero)
        if (amountToProcess > balance) {
            amountToProcess = balance;
        }

        balance -= amountToProcess;
        return amountToProcess;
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
