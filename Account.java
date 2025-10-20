public class Account {
    private String accountNumber;
    private String ownerName;
    private double balance;
    private int pin;

    public Account(String accountNumber, String ownerName, double balance, int pin) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
        this.pin = pin;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }
    public int getPin() { return pin; }

    public void setPin(int newPin) { this.pin = newPin; }
    public void deposit(double amount) { this.balance += amount; }
    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
