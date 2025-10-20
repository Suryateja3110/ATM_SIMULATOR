import java.util.HashMap;
import java.util.Map;

public class ATM {
    private Map<String, Account> accounts = new HashMap<>();
    private Account currentAccount = null;

    public ATM() {
        // Sample accounts
        accounts.put("ACC1001", new Account("ACC1001", "Alice", 5000.0, 1234));
        accounts.put("ACC1002", new Account("ACC1002", "Bob", 3000.0, 4321));
        accounts.put("ACC1003", new Account("ACC1003", "Charlie", 7000.0, 1111));
    }

    public boolean login(String accountNumber, int pin) {
        Account acc = accounts.get(accountNumber);
        if (acc != null && acc.getPin() == pin) {
            currentAccount = acc;
            return true;
        }
        return false;
    }

    public void logout() {
        currentAccount = null;
    }

    public Account getCurrentAccount() {
        return currentAccount;
    }
}
