import java.util.ArrayList;
import java.util.List;

public class Bank implements IBank {
    private List<IAccount> accounts;

    public Bank() {
        // Initialize the list to hold the accounts
        this.accounts = new ArrayList<>();
    }

    @Override
    public void OpenAccount(IAccount account) {
        // Add a new account object to the bank's list
        accounts.add(account);
    }

    @Override
    public void CloseAccount(int accountNumber) {
        // Look for the account by its number
        IAccount accountToClose = null;
        for (IAccount account : accounts) {
            if (account.GetAccountNumber() == accountNumber) {
                accountToClose = account;
                break;
            }
        }

        // If the account was found, check the balance before removing
        if (accountToClose != null) {
            if (accountToClose.GetCurrentBalance() >= 0) {
                accounts.remove(accountToClose);
            } else {
                // If in debt (negative balance), print the required error message
                System.out.println("Account " + accountNumber + " is not closed due to debt");
            }
        }
    }

    @Override
    public List<IAccount> GetAllAccounts() {
        return accounts;
    }

    @Override
    public List<IAccount> GetAllAccountsInDebt() {
        List<IAccount> inDebt = new ArrayList<>();
        for (IAccount account : accounts) {
            if (account.GetCurrentBalance() < 0) {
                inDebt.add(account);
            }
        }
        return inDebt;
    }

    @Override
    public List<IAccount> GetAllAccountsWithBalance(double balanceAbove) {
        List<IAccount> aboveBalance = new ArrayList<>();
        for (IAccount account : accounts) {
            if (account.GetCurrentBalance() > balanceAbove) {
                aboveBalance.add(account);
            }
        }
        return aboveBalance;
    }
}
